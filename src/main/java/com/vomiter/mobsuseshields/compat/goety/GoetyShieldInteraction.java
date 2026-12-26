package com.vomiter.mobsuseshields.compat.goety;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.entities.ally.illager.cultist.MaverickServant;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public final class GoetyShieldInteraction {
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        var player = event.getEntity();
        ItemStack shield = event.getItemStack();
        if (!(shield.getItem() instanceof ShieldItem)) return;
        if (!(event.getTarget() instanceof Mob mob) || !(mob instanceof IServant servant)) return;
        //Maverick has its own aiStep that is hard to integrate with.
        if (servant instanceof MaverickServant) return;
        if (player.isSpectator() || servant.getTrueOwner() != player || !servant.canHaveWeapon()) return;

        if (!event.getLevel().isClientSide()) {
            ItemStack previous = mob.getOffhandItem();
            mob.setItemSlot(EquipmentSlot.OFFHAND, shield.copyWithCount(1));
            if (!previous.isEmpty()) {
                servant.dropEquipment(EquipmentSlot.OFFHAND, previous);
            }
            mob.setGuaranteedDrop(EquipmentSlot.OFFHAND);
            if (!player.getAbilities().instabuild) {
                shield.shrink(1);
            }
            mob.playSound(SoundEvents.ARMOR_EQUIP_GENERIC, 1.0F, 1.0F);
        }

        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
        event.setCanceled(true);
    }
}
