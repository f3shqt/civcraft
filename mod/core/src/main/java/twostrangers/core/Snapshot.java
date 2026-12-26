package twostrangers.core;

import java.util.List;

/** The world as it stood at one moment. Never changes; a newer one replaces it. Town x and z are in tiles. months = months since the beginning, month = 0..11. */
public record Snapshot(long rev, int seed, int year, int month, int months, int people, List<Town> towns, List<Clan> clans, int lastEvent, double speed, boolean behind, double skipping, String trouble) {
	public record Town(int id, String name, int clan, int x, int z, int pop, int faith, int tool, String gov, int began, double food, double wood, double stone, double iron, double loyalty) {}
	/** seat = id of the leading town, leader = id of a person, towns and people as counted now. */
	public record Clan(int id, String name, int rgb, int began, int leader, int seat, int towns, int people) {}

	public Town town(int id) { for (Town t : towns) if (t.id() == id) return t; return null; }
	public Clan clan(int id) { for (Clan c : clans) if (c.id() == id) return c; return null; }
}
