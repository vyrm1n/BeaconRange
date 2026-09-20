package io.github.vyrm1n.beaconrange.mixin;

import io.github.vyrm1n.beaconrange.BeaconRange;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BeaconBlockEntity.class)
public class BeaconBlockEntityMixin {
    // The first double stored in applyEffects is the vanilla range: levels * 10 + 10.
    @ModifyVariable(method = "applyEffects", at = @At("STORE"), ordinal = 0)
    private static double beaconrange$scaleRange(double range) {
        return range * BeaconRange.config().rangeMultiplier;
    }
}
