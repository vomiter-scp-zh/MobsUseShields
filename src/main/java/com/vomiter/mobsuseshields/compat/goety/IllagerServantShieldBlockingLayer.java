package com.vomiter.mobsuseshields.compat.goety;

import com.Polarice3.Goety.client.render.model.IllagerServantModel;
import com.Polarice3.Goety.common.entities.ally.illager.VindicatorChefServant;
import com.Polarice3.Goety.common.entities.ally.illager.VindicatorServant;
import com.Polarice3.Goety.common.items.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.vomiter.mobsuseshields.ClientConfig;
import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.item.*;
import org.jetbrains.annotations.NotNull;

public class IllagerServantShieldBlockingLayer<T extends VindicatorServant, M extends IllagerServantModel<T>> extends ItemInHandLayer<T, M> {

    public IllagerServantShieldBlockingLayer(RenderLayerParent<T, M> p_234846_, ItemInHandRenderer p_234847_) {
        super(p_234846_, p_234847_);
    }

    @Override
    protected void renderArmWithItem(LivingEntity entity, ItemStack itemStack, ItemDisplayContext context, HumanoidArm humanoidArm, PoseStack p_117189_, MultiBufferSource p_117190_, int p_117191_) {
        if(!ClientConfig.HIDE_PILLAGER_SHIELD_IN_ARMS){
            var isHoldingShield = entity.getOffhandItem().getItem() instanceof ShieldItem;
            if (isHoldingShield){
                super.renderArmWithItem(
                        entity,
                        entity instanceof VindicatorChefServant && itemStack.getItem() instanceof AxeItem ? ModItems.COOKING_LADLE.get().getDefaultInstance(): itemStack,
                        context,
                        humanoidArm,
                        p_117189_,
                        p_117190_,
                        p_117191_
                );
                return;
            }
        }

        if (!entity.isUsingItem()) return;

        ItemStack using = entity.getUseItem();
        if (using.isEmpty()) return;
        if (using.getUseAnimation() != UseAnim.BLOCK) return;
        super.renderArmWithItem(
                entity,
                entity instanceof VindicatorChefServant && itemStack.getItem() instanceof AxeItem? ModItems.COOKING_LADLE.get().getDefaultInstance(): itemStack,
                context,
                humanoidArm,
                p_117189_,
                p_117190_,
                p_117191_
        );
    }
}