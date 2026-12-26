package twostrangers.core;

/** The whole map from a long way up: height, 0xrrggbb and kind of all 9216 tiles. rev goes up when anything changes. Read only. */
public record Far(int rev, short[] y, int[] rgb, String[] kind) {}
