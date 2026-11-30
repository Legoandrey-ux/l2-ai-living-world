import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Player-like names for AI characters: adjective + noun, matched by gender, no digits.
 * "TemnyVolk" (Dark Wolf), "LihayaLisa" (Dashing Fox) - reads like a nickname a person would pick.
 *
 * Standalone example: run with `java NameGenerator.java`.
 */
public class NameGenerator
{
	private static final String[] MALE_ADJ = { "Temny", "Zloy", "Lihoy", "Bystry", "Sery", "Hrabry", "Tihy", "Grozny", "Lesnoy", "Morskoy", "Stalnoy", "Nochnoy", "Lyuty", "Mudry" };
	private static final String[] MALE_NOUN = { "Volk", "Sokol", "Medved", "Voron", "Lis", "Kazak", "Vityaz", "Drakon", "Orel", "Strelok", "Rycar", "Shaman", "Molot", "Klinok", "Grom" };
	private static final String[] FEMALE_ADJ = { "Temnaya", "Zlaya", "Lihaya", "Bystraya", "Seraya", "Hrabraya", "Tihaya", "Groznaya", "Lesnaya", "Nochnaya", "Mudraya", "Hitraya" };
	private static final String[] FEMALE_NOUN = { "Lisa", "Volchica", "Koshka", "Vedma", "Sova", "Zvezda", "Zarya", "Rusalka", "Iskra", "Metel", "Strela", "Luna", "Vishnya" };

	private static final int MAX_LEN = 16; // client limit for character names

	private final Random rnd = new Random();
	private final Set<String> taken;

	public NameGenerator(Set<String> taken)
	{
		this.taken = taken;
	}

	/** Returns a free name, or null if every combination is taken. */
	public String next(boolean female)
	{
		final String[] adj = female ? FEMALE_ADJ : MALE_ADJ;
		final String[] noun = female ? FEMALE_NOUN : MALE_NOUN;

		// Random tries first - names stay varied while the pool is mostly free.
		for (int i = 0; i < 400; i++)
		{
			final String n = adj[rnd.nextInt(adj.length)] + noun[rnd.nextInt(noun.length)];
			if (fits(n))
			{
				return claim(n);
			}
		}
		// Then a full scan, so we never fail while a free combination exists.
		for (String a : adj)
		{
			for (String b : noun)
			{
				if (fits(a + b))
				{
					return claim(a + b);
				}
			}
		}
		return null;
	}

	private boolean fits(String n)
	{
		return (n.length() <= MAX_LEN) && !taken.contains(n.toLowerCase());
	}

	private String claim(String n)
	{
		taken.add(n.toLowerCase());
		return n;
	}

	public static void main(String[] args)
	{
		final NameGenerator gen = new NameGenerator(new HashSet<>());
		for (int i = 0; i < 10; i++)
		{
			System.out.println(gen.next(i % 2 == 1));
		}
	}
}
