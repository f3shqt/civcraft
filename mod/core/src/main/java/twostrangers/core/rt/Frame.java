package twostrangers.core.rt;

/** Variables that outlive one block or are seen by an inner function. Every generated scope is a subclass. */
public class Frame {
	public final Rt rt;
	public Frame(Rt rt) { this.rt = rt; }
}
