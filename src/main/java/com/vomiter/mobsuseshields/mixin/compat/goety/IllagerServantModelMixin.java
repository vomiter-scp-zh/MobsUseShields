package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.model.IllagerServantModel;
import com.vomiter.mobsuseshields.ClientConfig;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = IllagerServantModel.class, remap = false)
public abstract class IllagerServantModelMixin {

    @Shadow @Final public ModelPart arms;
    @Shadow @Final public ModelPart RightArm;
    @Shadow @Final public ModelPart LeftArm;

    @Inject(
            method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V",
            at = @At("RETURN")
    )
    private void mus$applyBlockUsePose(
            LivingEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if(!ClientConfig.HIDE_PILLAGER_SHIELD_IN_ARMS){
            var isHoldingShield = entity.getOffhandItem().getItem() instanceof ShieldItem;
            if (isHoldingShield){
                arms.visible = false;
                RightArm.visible = true;
                LeftArm.visible = true;
            }
        }

        if (!entity.isUsingItem()) return;

        ItemStack using = entity.getUseItem();
        if (using.isEmpty()) return;
        if (using.getUseAnimation() != UseAnim.BLOCK) return;

        arms.visible = false;
        RightArm.visible = true;
        LeftArm.visible = true;
        if (mus$usingRightArm(entity)) {
            this.RightArm.xRot = -0.95F;
            this.RightArm.yRot = -0.52F;
            this.RightArm.zRot = 0.0F;
        } else {
            this.LeftArm.xRot = -0.95F;
            this.LeftArm.yRot = 0.52F;
            this.LeftArm.zRot = 0.0F;
        }
    }

    @Unique
    private static boolean mus$usingRightArm(LivingEntity entity) {
        boolean mainArmRight = entity.getMainArm() == HumanoidArm.RIGHT;
        boolean usingMainHand = entity.getUsedItemHand() == InteractionHand.MAIN_HAND;
        return usingMainHand == mainArmRight;
    }

}
