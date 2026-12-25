package com.vomiter.mobsuseshields.common.entity.ai;

import com.vomiter.mobsuseshields.common.ICanUseShieldMob;
import net.minecraft.world.entity.Mob;

/** Shared by vanilla melee wrappers and optional integrations with custom melee goals. */
public final class ShieldMeleeControl {
    private static final int ANTICIPATION_CHECK_INTERVAL = 30;
    private long nextAnticipationCheckAtTick;

    public boolean canAttack(Mob mob) {
        return !(mob instanceof ICanUseShieldMob shieldMob)
                || shieldMob.mus$getMobShieldCombatStatus() != MobShieldCombatStatus.SHIELDING;
    }

    public boolean canContinueAttacking(Mob mob) {
        if (!canAttack(mob)) return false;
        if (mob instanceof ICanUseShieldMob shieldMob) {
            long currentTime = mob.level().getGameTime();
            if (shieldMob.mus$shouldAnticipate() && currentTime >= nextAnticipationCheckAtTick) {
                nextAnticipationCheckAtTick = currentTime + ANTICIPATION_CHECK_INTERVAL;
                shieldMob.mus$attemptToShield();
            }
        }
        return true;
    }
}
