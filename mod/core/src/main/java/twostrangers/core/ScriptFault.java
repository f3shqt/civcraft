package twostrangers.core;

/** Something in the JavaScript went wrong. The message is one plain line; where() is the script stack. */
public final class ScriptFault extends RuntimeException {
	private final String where;
	ScriptFault(String message, String where, Throwable cause) { super(message, cause); this.where = where; }
	public String where() { return where; }
}
