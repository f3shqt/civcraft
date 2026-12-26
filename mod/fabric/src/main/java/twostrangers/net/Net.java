package twostrangers.net;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Two packets carry everything between the strategy view and the world: Up asks or tells, Down answers or announces. */
public final class Net {
	private Net() {}

	/** what: "ask" (arg = kind + newline + json), "act" (arg = verb + newline + json) or "cam" (arg = "x z reach on"). id comes back with the reply. */
	public record Up(int id, String what, String arg) implements CustomPacketPayload {
		public static final Type<Up> TYPE = new Type<>(Identifier.fromNamespaceAndPath("twostrangers", "up"));
		public static final StreamCodec<RegistryFriendlyByteBuf, Up> CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, Up::id, ByteBufCodecs.STRING_UTF8, Up::what, ByteBufCodecs.STRING_UTF8, Up::arg, Up::new);
		@Override public Type<Up> type() { return TYPE; }
	}

	/** what: "reply" (json, id of the question), "hud" (json), "folk" (json), "far" (bytes, see ClientLink.far). */
	public record Down(int id, String what, byte[] data) implements CustomPacketPayload {
		public static final Type<Down> TYPE = new Type<>(Identifier.fromNamespaceAndPath("twostrangers", "down"));
		public static final StreamCodec<RegistryFriendlyByteBuf, Down> CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, Down::id, ByteBufCodecs.STRING_UTF8, Down::what, ByteBufCodecs.BYTE_ARRAY, Down::data, Down::new);
		@Override public Type<Down> type() { return TYPE; }
	}

	static void register() {
		PayloadTypeRegistry.serverboundPlay().register(Up.TYPE, Up.CODEC);
		PayloadTypeRegistry.clientboundPlay().registerLarge(Down.TYPE, Down.CODEC, 4 << 20);
	}
}
