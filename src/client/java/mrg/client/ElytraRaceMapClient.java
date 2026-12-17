package mrg.client;

import mrg.manager.TrackManager;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElytraRaceMapClient implements ClientModInitializer {

	public static final String MOD_ID = "elytra_race_map";
	public static final Logger LOGGER = LoggerFactory.getLogger("Elytra Race Map");

	@Override
	public void onInitializeClient() {
		LOGGER.info("Hello Fabric world!");

		TrackManager.init();
	}
}