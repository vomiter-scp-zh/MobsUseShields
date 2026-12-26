package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.model.DrownedServantModel;
import com.Polarice3.Goety.common.entities.ally.undead.zombie.ZombieServant;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DrownedServantModel.class, remap = false)
public abstract class DrownedServantModelMixin extends HumanoidModel<ZombieServant> {

    protected DrownedServantModelMixin(ModelPart root) {
        super(root);
    }

    @Inject(
            method = "setupAnim(Lcom/Polarice3/Goety/common/entities/ally/undead/zombie/ZombieServant;FFFFF)V",
            at = @At("RETURN")
    )
    private void mus$applyBlockUsePose(
            ZombieServant entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if (this.swimAmount <= 0.0F) return;
        if (!entity.isUsingItem() || entity.getUseItem().getUseAnimation() != UseAnim.BLOCK) return;

        boolean right = (entity.getUsedItemHand() == InteractionHand.MAIN_HAND)
                == (entity.getMainArm() == HumanoidArm.RIGHT);

        ModelPart arm = right ? rightArm : leftArm;
        arm.xRot = -0.95F;
        arm.yRot = right ? -0.52F : 0.52F;
        arm.zRot = 0.0F;
    }
}
