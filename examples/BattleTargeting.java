import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * How an AI fighter picks a target in a clan battle.
 *
 * Ideas:
 *  - Daggers and archers ("hunters") go for the back line: healers, buffers, mages.
 *  - Targets are spread: every ally already on a target makes it look 350 units "further away",
 *    so twenty bots don't all hit the same enemy.
 *  - Stay near the battle anchor: enemies too far from the battle centre are ignored.
 *  - A bit of human noise: with the bot's personal bias it sometimes hits a random nearby enemy.
 *
 * Simplified standalone model - the real code works with live game objects.
 * Run with `java BattleTargeting.java`.
 */
public class BattleTargeting
{
	enum Role { TANK, HEALER, BUFFER, MELEE, ARCHER, DAGGER, MAGE }

	record Unit(String name, Role role, double x, double y) {}

	static final double LEASH = 2200;          // do not chase further than this from the battle centre
	static final double CROWD_PENALTY = 350;   // per ally already attacking the target
	static final double RANDOM_RADIUS = 900;   // "human" random pick radius

	static boolean backLine(Role r)
	{
		return (r == Role.HEALER) || (r == Role.BUFFER) || (r == Role.MAGE);
	}

	static double dist(Unit a, Unit b)
	{
		return Math.hypot(a.x() - b.x(), a.y() - b.y());
	}

	/**
	 * @param me          the bot choosing a target
	 * @param enemies     living enemies on the field
	 * @param attackersOn how many of our side already attack each enemy
	 * @param ownBias     personal chance (0.15-0.40) to do "its own thing"
	 */
	static Unit pick(Unit me, Unit anchor, List<Unit> enemies, Map<Unit, Integer> attackersOn, double ownBias, Random rnd)
	{
		final List<Unit> inField = new ArrayList<>();
		for (Unit e : enemies)
		{
			if (dist(e, anchor) <= LEASH)
			{
				inField.add(e);
			}
		}
		if (inField.isEmpty())
		{
			return null;
		}

		// Human noise: sometimes just hit someone close.
		if (rnd.nextDouble() < ownBias)
		{
			final List<Unit> near = new ArrayList<>();
			for (Unit e : inField)
			{
				if (dist(me, e) <= RANDOM_RADIUS)
				{
					near.add(e);
				}
			}
			if (!near.isEmpty())
			{
				return near.get(rnd.nextInt(near.size()));
			}
		}

		final boolean hunter = (me.role() == Role.DAGGER) || (me.role() == Role.ARCHER);
		Unit best = null;
		double bestScore = Double.MAX_VALUE;
		for (Unit e : inField)
		{
			double score = dist(me, e) + (CROWD_PENALTY * attackersOn.getOrDefault(e, 0));
			if (hunter && backLine(e.role()))
			{
				score -= 1500; // hunters strongly prefer the back line
			}
			if (score < bestScore)
			{
				bestScore = score;
				best = e;
			}
		}
		return best;
	}

	public static void main(String[] args)
	{
		final Unit anchor = new Unit("centre", Role.MELEE, 0, 0);
		final List<Unit> enemies = List.of(
			new Unit("Tank", Role.TANK, 100, 0),
			new Unit("Healer", Role.HEALER, 700, 200),
			new Unit("Mage", Role.MAGE, 650, -150),
			new Unit("Runner", Role.MELEE, 3000, 0)); // too far from the battle - ignored
		final Map<Unit, Integer> on = new HashMap<>();
		on.put(enemies.get(1), 3); // three of ours already on the healer

		final Random rnd = new Random(1);
		final Unit dagger = new Unit("Dagger", Role.DAGGER, 0, 0);
		final Unit warrior = new Unit("Warrior", Role.MELEE, 0, 0);
		System.out.println("Dagger  -> " + pick(dagger, anchor, enemies, on, 0.0, rnd).name());  // Mage: back line, healer is crowded
		System.out.println("Warrior -> " + pick(warrior, anchor, enemies, on, 0.0, rnd).name()); // Tank: just the nearest
	}
}
