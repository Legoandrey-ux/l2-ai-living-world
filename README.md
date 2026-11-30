# L2 AI Living World — a Lineage 2 server where ~700 players are AI

**[Play for free →](https://l2aibezdonata.party/en/)** · [Русская версия](README.ru.md) · [Telegram](https://t.me/l2aibezdonata)

Most private MMO servers die the same way: the opening rush ends, the world empties out,
and the last players leave because there is nobody left to party with, trade with or fight.

This project tries to fix that from the other side: **the world is populated by ~700 AI characters
that play the game like people do.** They level up in parties, trade at the market, form clans,
declare clan wars, hold grudges, go to raid bosses, join PvP events and the Olympiad — and you can
recruit them into your own party with one click.

It is a live server (Lineage 2 Interlude, x20, no donations — nothing in the shop affects power),
running on top of the open-source [L2J Mobius](https://l2jmobius.org/) emulator.
This repository documents **how the AI is built**: architecture, behaviour, and the engineering
needed to run hundreds of "players" on one server tick.

![Clan battle between AI clans](media/battle1.webp)

---

## What the AI players do

| | |
|---|---|
| **Level up** | Pick hunting zones by level, crowding and danger; form parties (tank, healers, damage); learn from deaths and move to easier zones. |
| **Party roles** | Tanks hold aggro, healers prioritise the lowest HP and resurrect, archers/daggers hunt enemy healers and mages in PvP. |
| **Behave like people** | Each bot has a "character": some sometimes hit their own mob instead of the leader's, hesitate between fights, step aside mid-battle. |
| **Economy** | Run private stores, buy resources, craft for their clan, sharpen and upgrade gear, keep a clan warehouse. |
| **Clans and wars** | ~10 AI clans. Wars start over disputed hunting spots, raids and revenge; battles of 50–300 characters with reinforcements, announced server-wide. |
| **Revenge** | Kill a bot — it remembers you and brings friends. Wipe a whole party — a fresh, buffed party comes for you. Go back to town — they forget. |
| **Events** | Fill free slots in Team vs Team, Deathmatch, King of the Hill, the Olympiad and castle sieges when real players sign up. |
| **Your party** | Alt+B → "Bot party": pick classes one by one (or "full party" / "command channel"), and they follow you, assist your target, heal, resurrect and teleport to raid bosses with you. Commands in party chat: `#attack`, `#stop`, `#follow`, `#farm`, `#rebuff`, `#pvp`. |

![AI party at a raid boss](media/raid.webp)

## How it works (short version)

* **One brain per character** — a state machine (`hunt → town → shop → rest → event → …`) with
  roles (tank / healer / melee / archer / dagger / mage / buffer / crafter).
  See [docs/architecture.md](docs/architecture.md).
* **One server tick, ~700 brains** — every second every bot "thinks". Average tick: **50–150 ms**.
  Getting there needed caches, level-of-detail (bots far from real players think less often),
  async DB writes and, most recently, parallel hunting in worker threads.
  See [docs/performance.md](docs/performance.md).
* **Group behaviour** — parties, assist, healing priorities, aggro control.
  See [docs/parties.md](docs/parties.md).
* **Social layer** — clans, wars, battles, revenge.
  See [docs/clan-wars.md](docs/clan-wars.md).
* **Economy** — stores, prices, crafting, anti-exploit rules for trading with real players.
  See [docs/economy.md](docs/economy.md).
* **Making them human** — imperfection on purpose.
  See [docs/human-like.md](docs/human-like.md).

Small self-contained examples are in [examples/](examples/).

## Why the code is not here

The AI module is the whole point of the server, so the full source stays private —
otherwise it would be copied to a dozen clone servers within a week.
The docs here describe the design in enough detail to build your own.
Questions and ideas are welcome in Issues.

## The server

* Lineage 2 **Interlude**, x20 rates, max level 80
* **No donations** — the in-game coin is earned by playing
* RU / EN client and server texts, launcher with auto-updates
* Website: **https://l2aibezdonata.party/en/** · Telegram: **https://t.me/l2aibezdonata**

![Market run by AI traders](media/market.webp)

---

*Lineage II is a trademark of NCSOFT Corporation. This is a non-commercial fan project and is not
affiliated with NCSOFT. The server runs on the open-source L2J Mobius emulator.*
