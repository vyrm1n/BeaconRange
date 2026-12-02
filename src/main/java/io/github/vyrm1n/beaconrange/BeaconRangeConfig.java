package io.github.vyrm1n.beaconrange;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BeaconRangeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Multiplies the vanilla beacon range (10 blocks + 10 per pyramid level, so 20/30/40/50).
     * 1.0 is vanilla. The default of 2.0 gives 40/60/80/100.
     */
    public double rangeMultiplier = 2.0;

    /** fallback to defaults in case config broken */
    public static BeaconRangeConfig load(Path path) {
        BeaconRangeConfig config;
        try {
            config = read(path);
        } catch (IOException | JsonParseException e) {
            BeaconRange.LOGGER.error("Could not read {}, using defaults", path, e);
            return new BeaconRangeConfig();
        }
        config.save(path);
        return config;
    }

    /** Reads config file or uses default if not found */
    public static BeaconRangeConfig read(Path path) throws IOException, JsonParseException {
        if (!Files.exists(path)) {
            return new BeaconRangeConfig();
        }
        BeaconRangeConfig read = GSON.fromJson(Files.readString(path), BeaconRangeConfig.class);
        return read != null ? read.sanitized() : new BeaconRangeConfig();
    }

    public void save(Path path) {
        try {
            Files.writeString(path, GSON.toJson(this));
        } catch (IOException e) {
            BeaconRange.LOGGER.error("Could not write {}", path, e);
        }
    }

    private BeaconRangeConfig sanitized() {
        if (Double.isNaN(rangeMultiplier) || rangeMultiplier < 0) {
            BeaconRange.LOGGER.warn("Invalid rangeMultiplier {}, using 1.0", rangeMultiplier);
            rangeMultiplier = 1.0;
        }
        return this;
    }
}
