package io.github.vyrm1n.beaconrange;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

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

    public static BeaconRangeConfig load(Path path) {
        BeaconRangeConfig config = new BeaconRangeConfig();

        if (Files.exists(path)) {
            try {
                BeaconRangeConfig read = GSON.fromJson(Files.readString(path), BeaconRangeConfig.class);
                if (read != null) {
                    config = read;
                }
            } catch (Exception e) {
                BeaconRange.LOGGER.error("Could not read {}, using defaults", path, e);
                return config.sanitized();
            }
        }

        config = config.sanitized();
        // Write back so the file always exists and reflects the values in use.
        try {
            Files.writeString(path, GSON.toJson(config));
        } catch (IOException e) {
            BeaconRange.LOGGER.error("Could not write {}", path, e);
        }
        return config;
    }

    private BeaconRangeConfig sanitized() {
        if (Double.isNaN(rangeMultiplier) || rangeMultiplier < 0) {
            BeaconRange.LOGGER.warn("Invalid rangeMultiplier {}, using 1.0", rangeMultiplier);
            rangeMultiplier = 1.0;
        }
        return this;
    }
}
