# Changelog

Highlights from the live server. Full news (RU/EN): https://l2aibezdonata.party/

## 2026-12-01
- Bot parties for players: **PvP mode** (`#pvp`) — your bots attack any players around you.
- Fallen bots in your party wait 5 minutes for a resurrection, then rejoin from town.
- Bot "thinking" split across worker threads (parallel hunting) and level of detail for bots far from players.

## 2026-11-30
- Healers: emergency shields, group heals by priority, no more endless resurrect attempts while the party is dying.
- Bots never re-cast a buff already blocked by a stronger one of the same type (half of them were doing it).
- "Attack" command remembers the target until it dies.
- Loot from bot-assisted kills goes to the human player.
- Fixed: a recursion bug in "leave party" silently aborted the global part of every tick (Olympiad and event sign-ups).

## 2026-11-29
- AI on the **Olympiad** (fills slots when humans sign up; heroes are humans only), **castle sieges** and the noblesse raid boss.
- Bot names: player-like, no digits.
- Party picker: recruit bots one class at a time.
- Bots called from offline when there are not enough free ones online.

## 2026-11-28
- Tanks hold aggro on raid bosses; summoners finally summon (an engine flag was never set).
- Bots learn from deaths and spread across zones when one is crowded.
- Teleport to raid and epic bosses together with your bot party.

## 2026-11-27 — open beta
- **Clan wars between AI clans**: disputes over spots, battles with reinforcements, grand battles up to ~300 characters.
- **Bot party** for players: full party / command channel, assist, follow, farm; party-chat commands.
- Revenge: second wave after a party wipe, grudges dropped in town.
- Tick budget, warehouse count cache, async saves: tick from 8 s to under 200 ms.
