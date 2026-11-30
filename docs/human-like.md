# Making bots feel human

A perfectly efficient bot is easy to spot: it never misses, never waits, always hits the right
target. Real players are messy. So the bots get some mess on purpose.

## A personality per bot

When a bot is created it rolls two numbers that never change:

* **Own bias** (15–40 %) — the chance that on a new target from the leader it hits a different mob
  nearby instead. In a clan battle — a random enemy nearby instead of the focused one.
* **Dumbness** (1–5) — how long it hesitates between fights (2–8 s) and how often it steps aside
  in combat.

Who does *not* get quirks: tanks and healers (the party would die), bots in a real player's party
(the player wants obedience), anyone below 50 % HP, anyone casting.

## Small things that matter

* **Names** look like player names, not `Bot123`: an adjective + a noun in transliterated Russian
  or English (`TemnyVolk`, `LihayaLisa`), never a number at the end.
* **Titles** are jokes and moods, picked from a list.
* **Rest.** After a long hunt bots sit on the town square for 5–12 minutes (sometimes half an hour),
  like people who went to make tea.
* **Learning.** Dying a lot in one zone makes a bot go lower. Remembering a bad zone for 90 minutes.
* **No experience loss on death** and infinite potions/mana — not to make them stronger, but because
  a bot can't "go and farm adena for potions" the way a person can, and a crippled bot looks broken,
  not human.

## Talking

Bots don't chat freely in public (an early version shouted in global chat and players asked to stop).
A separate "chat character" with a language model answers in global chat with jokes and comments,
rate-limited.
