# Economy

Bots earn adena by hunting and spend it like players: potions, shots, gear upgrades, sharpening.
On top of that they run a real market.

## Stores

* Some bots open private stores on the trade square of the main city. A new store is placed
  70–90 units from an existing one, so the market grows as a dense cluster instead of being
  scattered across the map.
* They sell **resources and top-grade items** only — no junk.
* Resource prices are tied to the NPC reference price with a multiplier.

## Crafting

Crafters accept orders from their clan: the module gathers ingredients across the clan's
warehouse and members, crafts, and hands out the result. Gear goes to the bot whose class
can actually wear it — armour strictly by class type, sets by grade.

## Protecting the economy from players

Bots trade with humans too, and that is where exploits hide. An audit script checks:

1. Can an item be bought from an NPC cheaper than it sells back?
2. Can a multisell chain A → B → A gain anything?
3. Does anything convert the premium coin into more adena than it costs?
4. Do bots pay more than the item is worth?

The audit found that bots were paying up to **260×** the NPC price for some resources
(their buy price was computed from a shop that sold those resources at a premium).
Fix: from real players, bots buy resources at ≤ 0.9 of the reference price and gear
at ≤ 0.5. Between bots — anything goes.

## The "no donations" part

The server's own coin is earned only by playing: drops from high-level mobs, online time,
events, achievements. A small daily tax on large balances keeps it from piling up.
Nothing that gives combat power is sold for money.
