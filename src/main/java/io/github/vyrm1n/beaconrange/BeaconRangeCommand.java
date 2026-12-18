package io.github.vyrm1n.beaconrange;

import com.google.gson.JsonParseException;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DoubleArgument;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.math.BigDecimal;

/*
 * /beaconrange                     shows current multiplier (FFA)
 * /beaconrange set <multiplier>    changes mult and saves config (OPs)
 * /beaconrange reload              re-read config/beaconrange.json (OPs)
 */
public final class BeaconRangeCommand {
    /** Vanilla range of the full pyramid. */
    private static final int MAX_VANILLA_RANGE = 50;

    private BeaconRangeCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context, Commands.CommandSelection selection) {
        dispatcher.register(Commands.literal("beaconrange")
                .executes(ctx -> show(ctx.getSource()))
                .then(Commands.literal("set")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("multiplier", DoubleArgument.doubleArg(0))
                                .executes(ctx -> set(ctx.getSource(), DoubleArgument.getDouble(ctx, "multiplier")))))
                .then(Commands.literal("reload")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                        .executes(ctx -> reload(ctx.getSource()))));
    }

    private static int show(CommandSourceStack source) {
        source.sendSuccess(() -> Component.literal("Beacon range multiplier is " + describe(BeaconRange.config().rangeMultiplier)), false);
        return 1;
    }

    private static int set(CommandSourceStack source, double multiplier) {
        BeaconRange.setRangeMultiplier(multiplier);
        source.sendSuccess(() -> Component.literal("Beacon range multiplier set to " + describe(multiplier)), true);
        return 1;
    }

    private static int reload(CommandSourceStack source) {
        try {
            BeaconRange.reloadConfig();
        } catch (IOException | JsonParseException e) {
            BeaconRange.LOGGER.warn("Could not reload config: {}", e.getMessage());
            source.sendFailure(Component.literal("Could not read config/beaconrange.json, keeping the current multiplier: " + e.getMessage()));
            return 0;
        }
        source.sendSuccess(() -> Component.literal("Reloaded config, beacon range multiplier is " + describe(BeaconRange.config().rangeMultiplier)), true);
        return 1;
    }

    private static String describe(double multiplier) {
        return format(multiplier) + " (max range " + format(multiplier * MAX_VANILLA_RANGE) + " blocks)";
    }

    private static String format(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }
}
