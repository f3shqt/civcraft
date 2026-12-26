package twostrangers.core;

/** Where somebody is at one moment. x, y, z in blocks (feet), a in radians (0 = +x, PI/2 = +z). say is null when quiet; sayEvent is the event they are talking about. */
public record Person(int id, String name, double x, double y, double z, double a, String pose, String act, String hold, boolean inside, boolean kid, double speed, String say, int sayEvent, int sayTo) {}
