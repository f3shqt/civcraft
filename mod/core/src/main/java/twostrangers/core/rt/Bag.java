package twostrangers.core.rt;

import java.util.HashMap;
import org.mozilla.javascript.Undefined;

/** Map and Set. Keeps the order things were added in, and may be changed while somebody walks through it. */
public final class Bag extends Thing {
	static final class Node { final Object k; Object v; Node next, prev; boolean gone; Node(Object k) { this.k = k; } }
	final boolean set;
	private final HashMap<Object, Node> m = new HashMap<>();
	final Node head = new Node(null); // before the first
	private Node last = head;
	Bag(boolean set) { this.set = set; }
	int family() { return set ? Rt.SET : Rt.MAP; }
	@Override public String getClassName() { return set ? "Set" : "Map"; }
	private static Object key(Object k) {
		if (k instanceof Double d) return d == 0 ? (Object) 0.0 : d;
		if (k instanceof Number n) return n.doubleValue() == 0 ? (Object) 0.0 : (Object) n.doubleValue();
		if (k instanceof CharSequence s) return s.toString();
		return Undefined.isUndefined(k) ? U : k;
	}
	int size() { return m.size(); }
	Object get(Object k) { Node n = m.get(key(k)); return n == null ? U : n.v; }
	boolean hasKey(Object k) { return m.containsKey(key(k)); }
	void put(Object k, Object v) {
		k = key(k);
		Node n = m.get(k);
		if (n == null) { n = new Node(k); m.put(k, n); n.prev = last; last.next = n; last = n; }
		n.v = v;
	}
	boolean remove(Object k) {
		Node n = m.remove(key(k));
		if (n == null) return false;
		n.gone = true; n.prev.next = n.next;
		if (n.next != null) n.next.prev = n.prev; else last = n.prev;
		return true;
	}
	void clear() { for (Node n = head.next; n != null; n = n.next) { n.gone = true; n.prev = head; } m.clear(); head.next = null; last = head; }
	/** The node after this one, even when this one was removed meanwhile. */
	static Node after(Node n) { while (n.gone) n = n.prev; return n.next; }
	@Override Object own(Object key) { return "size".equals(key) ? (Object) Rt.box(m.size()) : NOT_FOUND; }
}
