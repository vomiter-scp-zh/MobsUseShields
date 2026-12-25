package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.model.ZombieServantModel;
import com.Polarice3.Goety.client.render.model.ZombieVillagerServantModel;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombieVillagerServantModel.class)
public abstract class ZombieVillagerServantModelMixin<T extends Owned> extends HumanoidModel<T>{

    private ZombieVillagerServantModelMixin(ModelPart p_170677_) {
        super(p_170677_);
    }

    @Inject(
            method = "setupAnim(Lcom/Polarice3/Goety/common/entities/neutral/Owned;FFFFF)V",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private void mus$applyBlockUsePose(
            T entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if (!(entity instanceof Mob)) {
            return;
        }

        if (!entity.isUsingItem()) {
            return;
        }

        ItemStack using = entity.getUseItem();
        if (using.isEmpty()) {
            return;
        }

        if (using.getUseAnimation() != UseAnim.BLOCK) {
            return;
        }

        if (mus$usingRightArm(entity)) {
            this.rightArm.xRot = -0.95F;
            this.rightArm.yRot = -0.52F;
            this.rightArm.zRot = 0.0F;
        } else {
            this.leftArm.xRot = -0.95F;
            this.leftArm.yRot = 0.52F;
            this.leftArm.zRot = 0.0F;
        }

        if (mus$usingRightArm(entity)) {
            this.rightArmPose = ArmPose.BLOCK;
        } else {
            this.leftArmPose = ArmPose.BLOCK;
        }
    }

    @Unique
    private static boolean mus$usingRightArm(LivingEntity entity) {
        boolean mainArmRight = entity.getMainArm() == HumanoidArm.RIGHT;
        boolean usingMainHand = entity.getUsedItemHand() == InteractionHand.MAIN_HAND;
        return usingMainHand == mainArmRight;
    }
}
