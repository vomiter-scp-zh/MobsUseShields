package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.common.entities.ai.ModMeleeAttackGoal;
import com.vomiter.mobsuseshields.common.entity.ai.ShieldControlledMeleeGoal;
import com.vomiter.mobsuseshields.common.entity.ai.ShieldMeleeControl;
import net.minecraft.world.entity.PathfinderMob;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Goety's melee base extends Goal directly, bypassing vanilla melee wrappers. */
@Mixin(value = ModMeleeAttackGoal.class)
public abstract class ModMeleeAttackGoalMixin implements ShieldControlledMeleeGoal {
    @Shadow @Final public PathfinderMob mob;

    @Unique
    private final ShieldMeleeControl mus$shieldMeleeControl = new ShieldMeleeControl();

    @Inject(method = "canUse()Z", at = @At("HEAD"), cancellable = true)
    private void mus$yieldToShield(CallbackInfoReturnable<Boolean> cir) {
        if (!mus$shieldMeleeControl.canAttack(mob)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "canContinueToUse()Z", at = @At("HEAD"), cancellable = true)
    private void mus$checkShieldAnticipation(CallbackInfoReturnable<Boolean> cir) {
        if (!mus$shieldMeleeControl.canContinueAttacking(mob)) {
            cir.setReturnValue(false);
        }
    }
}
