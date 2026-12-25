package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.model.PlayerZombieModel;
import com.Polarice3.Goety.client.render.model.ZPiglinModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {PlayerZombieModel.class, ZPiglinModel.class}, remap = false)
public abstract class PlayerZombieModelMixin extends HumanoidModel<Mob> {

    protected PlayerZombieModelMixin(ModelPart root) {
        super(root);
    }

    @Inject(
            method = "setupAnim(Lnet/minecraft/world/entity/Mob;FFFFF)V",
            at = @At("RETURN")
    )
    private void mus$applyBlockUsePose(
            Mob entity,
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

        ModelPart arm = right ? rightArm : leftArm;
        arm.xRot = -0.95F;
        arm.yRot = right ? -0.52F : 0.52F;
        arm.zRot = 0.0F;

        if ((Object) this instanceof PlayerZombieModel<?> model) {
            (right ? model.rightSleeve : model.leftSleeve).copyFrom(arm);
        } else if ((Object) this instanceof ZPiglinModel<?> model) {
            (right ? model.rightSleeve : model.leftSleeve).copyFrom(arm);
        }
    }
}
