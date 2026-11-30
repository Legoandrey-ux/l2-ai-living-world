# Parties

A party of AI is a small team with a leader (usually a melee fighter or tank), up to 9 members,
one tank, healers in rotation, and damage dealers. About 5 % of bots prefer to play solo.

## Who does what

```mermaid
flowchart TB
    L[Leader<br/>picks the next mob] --> A[Damage dealers<br/>assist the leader's target]
    L --> T[Tank<br/>pulls aggro to itself]
    H[Healers] -->|lowest HP first| A
    H --> T
    H -->|dead member| R[Resurrect]
```

**Leader.** Chooses the target: mobs already attacking the party come first, then the nearest
reachable mob of a suitable level. Unreachable mobs (inside walls, on another floor) are marked bad
for two minutes, so the party doesn't get stuck running at a wall.

**Tank.** If the target is hitting anyone but the tank, it uses a single-target aggro skill;
on raid bosses it refreshes aggro every few seconds.

**Healers.** Priorities, from first to last:
1. Emergency shield on a member about to die.
2. Group heal if two or more members are hurt.
3. Single big heal on the lowest HP.
4. Resurrect the dead — but not at the cost of the living: if anyone is below 60 % HP,
   heal first. One corpse gets three attempts, then a one-minute pause.

**Damage dealers.** Assist the leader. Mages lead with their strongest nuke and use debuffs only
while it is on cooldown. Archers keep distance. Warlords use area stun on groups.

**Buffs.** Before hunting — a full buff. A bot never re-casts a self-buff that is already active
*or blocked by a stronger buff of the same type* — a subtle bug that once had half the bots
buffing themselves every 30 seconds instead of fighting.

## Bots in a real player's party

The "Bot party" menu lets a player recruit bots by class, a full party, or three extra parties
in a command channel. Such bots switch to a different mode:

| Mode | Behaviour |
|---|---|
| Assist (default) | Attack the player's target; with `#attack` the target is remembered until it dies. |
| Stop | Stand still. |
| Follow | Follow without fighting. |
| Farm | Hunt on their own within 1200 of the player. |
| PvP | Attack any players and their pets within 900 of the player (not your party). |

They always keep a full buff, never sit down at a boss, teleport to the player if left behind,
and **never leave the party on their own** — not for events, clan wars, sieges, or "my zone is too easy".
Loot from kills goes to the human, not to the bot that dealt the most damage.
