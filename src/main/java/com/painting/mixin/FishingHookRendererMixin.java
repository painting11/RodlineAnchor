package com.painting.mixin;

import net.minecraft.client.renderer.entity.FishingHookRenderer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FishingHookRenderer.class)
public class FishingHookRendererMixin {
	@Inject(method = "getHoldingArm", at = @At("RETURN"), cancellable = true)
	private static void rodlineanchor$fixFishingLineArm(Player player, CallbackInfoReturnable<HumanoidArm> cir) {
		if (player.getMainHandItem().getItem() instanceof FishingRodItem
			|| player.getOffhandItem().getItem() instanceof FishingRodItem) {
			return;
		}
		HumanoidArm mainArm = player.getMainArm();
		if (cir.getReturnValue() == mainArm.getOpposite()) {
			cir.setReturnValue(mainArm);
		}
	}
}
