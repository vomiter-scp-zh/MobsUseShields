package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.model.MaverickServantModel;
import com.Polarice3.Goety.common.entities.ally.illager.cultist.MaverickServant;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MaverickServantModel.class, remap = false)
public abstract class MaverickServantModelMixin {

    @Shadow @Final private ModelPart right_arm;
    @Shadow @Final private ModelPart left_arm;

    @Inject(
            method = "setupAnim(Lcom/Polarice3/Goety/common/entities/ally/illager/cultist/MaverickServant;FFFFF)V",
            at = @At("RETURN")
    )
    private void mus$applyBlockUsePose(
            MaverickServant entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if (!entity.isUsingItem() || entity.getUseItem().getUseAnimation() != UseAnim.BLOCK) return;

        boolean right = (entity.getUsedItemHand() == InteractionHand.MAIN_HAND)
                == (entity.getMainArm() == HumanoidArm.RIGHT);

        ModelPart arm = right ? right_arm : left_arm;
        arm.xRot = -0.95F;
        arm.yRot = right ? -0.52F : 0.52F;
        arm.zRot = 0.0F;
    }
}
