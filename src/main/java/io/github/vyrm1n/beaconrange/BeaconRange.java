package io.github.vyrm1n.beaconrange;

import com.google.gson.JsonParseException;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;

public class BeaconRange implements ModInitializer {
    public static final String MOD_ID = "beaconrange";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static Path configPath;
    private static volatile BeaconRangeConfig config = new BeaconRangeConfig();

    @Override
    public void onInitialize() {
        configPath = FabricLoader.getInstance().getConfigDir().resolve(MOD_ID + ".json");
        config = BeaconRangeConfig.load(configPath);
        LOGGER.info("Beacon range multiplier: {}", config.rangeMultiplier);

        CommandRegistrationCallback.EVENT.register(BeaconRangeCommand::register);
    }

    public static BeaconRangeConfig config() {
        return config;
    }

    /** Re-read the config, keep currents if parsing  doesnt work. Else an error >:D */
    public static void reloadConfig() throws IOException, JsonParseException {
        BeaconRangeConfig reloaded = BeaconRangeConfig.read(configPath);
        reloaded.save(configPath);
        config = reloaded;
        LOGGER.info("Reloaded config, beacon range multiplier: {}", reloaded.rangeMultiplier);
    }

    public static void setRangeMultiplier(double multiplier) {
        BeaconRangeConfig updated = new BeaconRangeConfig();
        updated.rangeMultiplier = multiplier;
        updated.save(configPath);
        config = updated;
        LOGGER.info("Beacon range multiplier set to {}", multiplier);
    }
}
