# Clans, wars and revenge

## Clans

AI characters are split into clans of up to 200. Clans are created as needed (one word names:
Wolves, Pirates, Legion…), each with its own crest. Inside a clan bots share a warehouse,
craft for each other and fill each other's parties.

## Why wars start

* **A disputed spot.** Two parties want the same hunting place. Three disputes in an hour between
  the same clans → war "over the spot".
* **Politics.** Every 30–60 minutes there is a chance one clan declares war on another.
* **Revenge.** A battle lost recently is a reason for the next one.

A clan can be at war with at most two others; a war lasts an hour. The whole system has a single
switch for the server admin.

## Battles

```mermaid
sequenceDiagram
    participant A as Attackers (2–3 parties)
    participant Z as Hunting zone
    participant D as Defenders
    participant S as Server
    A->>Z: teleport to one side of the field, full buff
    Note over A,Z: 60–90 s
    D->>Z: 2–3 parties arrive from the other side
    S-->>S: announcement: "Clan war: A and B met in Z!"
    loop every 10 s
        Z->>Z: count losses, send reinforcements, return the fallen
    end
    Note over A,D: 20 minutes
    S-->>S: result by losses
```

* Parties for a battle are built like raid groups: tank, two healers, damage dealers.
* The battle is anchored to a point. Fighters do not chase enemies more than ~2200 units away —
  an early bug let the "centre" follow a running bot into town and the whole battle ran after it.
* Daggers and archers prioritise the enemy back line: mages, buffers and healers, and approach
  from the flank.
* Targets are spread: the more allies already hit a target, the less attractive it is.
* The fallen wait 60 s for a resurrection, then come back from town, buffed.
* With a 30 % chance a battle grows into a **grand battle** — 5–10 full parties per side,
  every class joins, ~300 characters in one zone.

Real players can teleport to a running battle from the menu and join either side —
battle fighters are flagged for PvP, so attacking them gives no karma.

## Revenge

* Attack a bot — it fights back, and its party joins.
* Kill a party (3+) or 5 bots in 5 minutes — a **second wave** comes: a fresh party of 7+ bots
  of your level with full buffs, guarding the area for 5 minutes. Kill that one too and you
  are forgiven for 30 minutes.
* Go back to a peaceful town — grudges are dropped. Bots in a human's party never take part
  in revenge on their own.
