package com.vomiter.mobsuseshields.mixin.compat.goety;

import com.Polarice3.Goety.client.render.VindicatorChefServantRenderer;
import com.Polarice3.Goety.client.render.VindicatorServantRenderer;
import com.Polarice3.Goety.client.render.model.IllagerServantModel;
import com.Polarice3.Goety.common.entities.ally.illager.VindicatorServant;
import com.vomiter.mobsuseshields.compat.goety.IllagerServantShieldBlockingLayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VindicatorChefServantRenderer.class)
public abstract class VindicatorChefServantRendererMixin <T extends VindicatorServant> extends MobRenderer<T, IllagerServantModel<T>> {
    private VindicatorChefServantRendererMixin(EntityRendererProvider.Context p_174304_, EntityModel p_174305_, float p_174306_) {
        super(p_174304_, (IllagerServantModel<T>) p_174305_, p_174306_);
    }

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void mus$addShieldBlockingLayer(
            EntityRendererProvider.Context renderManagerIn, CallbackInfo ci
    ) {
        this.addLayer(new IllagerServantShieldBlockingLayer(
                (VindicatorChefServantRenderer) (Object) this,
                renderManagerIn.getItemInHandRenderer()
        ));
    }
}

