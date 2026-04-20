package vinit.tutorialmod.net.item;

import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionHand;

public class TntBowItem extends BowItem {

    public TntBowItem(Item.Properties properties) {
        super(properties);
    }

    // 1. Changed "void" to "boolean"
    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        if (entityLiving instanceof Player player) {

            int drawDuration = this.getUseDuration(stack, entityLiving) - timeLeft;
            float power = BowItem.getPowerForTime(drawDuration);

            // If they just tapped right click, don't shoot and return false
            if (power < 0.1D) return false;

            if (!level.isClientSide()) {
                for (int i = -1; i <= 1; i++) {
                    PrimedTnt tnt = new PrimedTnt(level, player.getX(), player.getEyeY() - 0.1, player.getZ(), player);
                    tnt.setFuse(40);

                    Vec3 look = player.getLookAngle();
                    Vec3 spread = look.yRot(i * 0.15F);

                    tnt.setDeltaMovement(spread.x * power * 2.5, spread.y * power * 2.5 + 0.2, spread.z * power * 2.5);
                    level.addFreshEntity(tnt);
                }
            }

            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TNT_PRIMED, SoundSource.PLAYERS, 1.0F, 1.0F);

            // 2. Fixed the mapping error by explicitly stating the EquipmentSlot
            EquipmentSlot slot = player.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
            stack.hurtAndBreak(1, player, slot);

            // Successfully fired!
            return true;
        }
        return false;
    }
}