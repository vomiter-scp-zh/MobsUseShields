package com.vomiter.mobsuseshields.common.entity.ai;

import com.vomiter.neurolib.common.entity.generic.MutatedMeleeGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class MobUseShieldAttackGoal extends MutatedMeleeGoal implements ShieldControlledMeleeGoal {
    MeleeAttackGoal basic;
    private final ShieldMeleeControl shieldMeleeControl = new ShieldMeleeControl();

    public MobUseShieldAttackGoal(MeleeAttackGoal basicGoal){
        super(basicGoal);
        basic = basicGoal;
        this
            .setExtraUseCheck(goal -> shieldMeleeControl.canAttack(mob))
            .setExtraContinueCheck(goal -> shieldMeleeControl.canContinueAttacking(mob));
    }

    @Override
    public void start(){
        basic.start();
    }

    @Override
    public void stop() {
        basic.stop();
    }

    @Override
    public void tick() {
        basic.tick();
    }
}
