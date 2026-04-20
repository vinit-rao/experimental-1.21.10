package vinit.tutorialmod.net.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.MagmaBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MagmaBlock.class)
public class MagmaBlockMixin {

    // In Mojang mappings, World is Level, and onSteppedOn is stepOn
    @Inject(method = "stepOn", at = @At("HEAD"), cancellable = true)
    private void onSteppedOnModified(Level level, BlockPos pos, BlockState state, Entity entity, CallbackInfo ci) {

        // isClient() becomes isClientSide()
        if (!level.isClientSide() && entity instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity) entity;
            livingEntity.heal(1.0F);
        }

        ci.cancel();
    }
}