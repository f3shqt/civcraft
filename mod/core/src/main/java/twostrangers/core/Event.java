package twostrangers.core;

/** Something that happened. x and z are in tiles, -1 when it has no place. because = ids of the events that led to it, tipped = the number that tipped it, in words. */
public record Event(int id, int year, int month, int importance, String kind, String type, String text, int x, int z, int[] towns, int[] people, int[] clans, int[] because, String tipped) {}
