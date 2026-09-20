package io.github.vyrm1n.beaconrange;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeaconRange implements ModInitializer {
    public static final String MOD_ID = "beaconrange";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static BeaconRangeConfig config = new BeaconRangeConfig();

    @Override
    public void onInitialize() {
        config = BeaconRangeConfig.load(FabricLoader.getInstance().getConfigDir().resolve(MOD_ID + ".json"));
        LOGGER.info("Beacon range multiplier: {}", config.rangeMultiplier);
    }

    public static BeaconRangeConfig config() {
        return config;
    }
}
