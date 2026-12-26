package twostrangers.client;

import net.fabricmc.api.ClientModInitializer;

public class TwoStrangersClient implements ClientModInitializer {
	@Override public void onInitializeClient() { CivClient.init(); }
}
