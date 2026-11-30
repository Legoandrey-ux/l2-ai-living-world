# Performance: 700 brains on one tick

All bots think on **one tick per second**. The world is shared — warehouses, the market, the party
board, clan politics — so the first version was single-threaded on purpose: no locks, no races.

The problem: at 700+ bots one tick took **8 seconds** right after start, and 250–400 ms later on.
The target was < 150 ms so the server stays smooth for real players.

## What helped (in order of impact)

### 1. Profile before guessing
Thread dumps every few hundred ms (`jcmd <pid> Thread.print`), counting which methods are on top.
The first profile was a surprise: **58 % of the tick** was counting items in clan warehouses.

### 2. Cache inside one operation
Crafting orders looked up "how many of item X does the clan have" thousands of times over
warehouses with ~13 000 entries. A per-operation count cache, invalidated on every add/remove,
removed it from the profile completely.

### 3. Move I/O off the tick
* Auto-save of a bot (every 5 min) → background thread, at most one at a time.
* Item transfers to the clan warehouse → DB writes go to a single "bot DB" thread
  (order is preserved, the write takes the current state under a lock).
  This was ~25 % of the tick.

### 4. Tick budget
Heavy "town business" (warehouse, crafting, orders, market) is skipped if the tick has already
used 250 ms — the bot does it next second. The bot queue also starts from a different bot each
tick, so nobody is always last.

### 5. Level of detail
Like a game engine that only animates what the camera sees: a bot that is **not in combat and
far from every real player** (> 3500 units) thinks once every 3 ticks. Combat, events, clan battles,
parties with humans and dead-and-waiting bots always think every tick — leveling speed is unchanged.

### 6. Parallel hunting (latest)
Each tick is split:

1. **Main thread** — every bot runs its "shared" logic (town, market, clans).
   A bot that reaches combat doesn't fight yet — it is put into a list.
2. **Worker threads** — the list is split into tasks: **a whole party is one task**
   (the leader commands its members in the same thread), solo bots go in batches of 20.
   `invokeAll` with a timeout acts as a barrier.
3. **Main thread again** — anything that touched *other* parties (inviting strangers,
   recruiting a resurrector, contesting a spot) was deferred with `later(...)` and runs here.

Rules that make it safe:
* Code that touches another party, warehouses, the market or declares wars starts with
  `serialOnly()` — in a worker thread it throws a `Defer`, and the bot simply repeats its hunt
  in the main thread.
* Shared static collections are concurrent.
* A runtime switch (1 / 2 / 4 / 6 threads) without restarting the server.

Result on a 500-bot test: tick 62–68 ms → 40–50 ms; the parallel part takes 3–4 ms.

## Numbers today

| | |
|---|---|
| Bots in the world | ~700 (of ~1000 accounts) |
| Average tick | 50–150 ms |
| Clan battle | up to ~300 characters in one zone |
| Server | 8 vCPU, 24 GB RAM, Java heap 10 GB |

## Lesson learned the hard way

A one-line bug once turned "leave party" into infinite recursion. `StackOverflowError` is an
`Error`, not an `Exception`, so it flew past `catch (Exception)` and silently aborted the rest of every
tick — the Olympiad and event sign-ups at the end of the tick just stopped running. It was only
visible in the service's stdout, not in the server's error log. Catch `Throwable` around each bot,
and log it.
