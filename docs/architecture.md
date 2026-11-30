# Architecture

The AI lives inside the game server as a script module. Every AI character is a normal
`Player` object in the world — same stats, skills, items, party and clan rules as a human.
The only difference: there is no network client behind it. Instead, a **brain** decides what
the character does.

```mermaid
flowchart LR
    T[Server tick<br/>once per second] --> L[LivingBots<br/>tick all brains]
    L --> B1[Brain #1]
    L --> B2[Brain #2]
    L --> Bn[Brain #700]
    L --> G[Global ticks<br/>clans, wars, events,<br/>olympiad, market]
    B1 --> P1[Player object<br/>in the game world]
```

## The brain

Each brain is a state machine plus a role.

**Roles** — decided by class: `TANK`, `HEALER`, `MELEE`, `ARCHER`, `DAGGER`, `MAGE`, `BUFFER`,
`SPOILER`, `CRAFTER`. A role defines how the bot fights, where it stands in a party and which
skills it prefers.

**States** (simplified):

```mermaid
stateDiagram-v2
    [*] --> TOWN
    TOWN --> SHOP: needs potions / gear / shots
    SHOP --> TOWN
    TOWN --> TO_GATEKEEPER: picked a hunting zone
    TO_GATEKEEPER --> HUNT: teleported
    HUNT --> TOWN: low on supplies, weight, outgrown zone, too many deaths
    HUNT --> DEAD
    DEAD --> HUNT: resurrected by party healer
    DEAD --> TOWN: waited, gave up
    TOWN --> REST: relax on the square
    REST --> TOWN
    TOWN --> STORE: open a private store
    STORE --> TOWN
    TOWN --> EVENT: signed up for TvT / Deathmatch / Olympiad
    EVENT --> TOWN
```

Each tick the brain:

1. Handles emergencies first — dead, being attacked while sitting, stuck in a teleport.
2. Checks "external" duties — is it in a real player's party? in a clan battle? on an event?
3. Runs the current state.

## Knowledge

The bots don't "see" the world — they read it from the server. A knowledge module keeps:

* **Hunting zones** with level ranges, mob counts and a computed *capacity* (how many players fit).
* **Danger** — zones with social mobs and elite guards are excluded or penalised.
* **Death memory** — each bot remembers where it died in the last two hours.
  4+ deaths in an hour shifts its zone choice 3 levels down, 6+ deaths — 5 levels down.
  A zone where it died twice in 90 minutes is avoided.
* **Crowding** — if a zone is over capacity, party leaders sometimes move their group elsewhere.

## Memory and persistence

Long-lived bot memory (titles, grudges, statistics, clan politics) lives in a small key-value table
`(charId, key) → value`. Writes are batched and flushed in the background. Character data itself
(items, level, skills) is saved by the normal server code.

## Talking to the rest of the server

The module plugs into the server through listeners (`onKill`, `onDeath`, `onPartyChat`, `onLevelUp`…)
and a few small hooks in the core (for example "who gets the loot" and "olympiad buff before a match").
Everything else is regular script code.
