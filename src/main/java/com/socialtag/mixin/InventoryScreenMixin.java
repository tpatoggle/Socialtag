package com.socialtag.mixin;

import com.socialtag.render.SocialCardRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public class InventoryScreenMixin {

	@Inject(method = "drawMouseoverTooltip", at = @At("TAIL"))
	private void onRenderTooltip(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
		InventoryScreen screen = (InventoryScreen) (Object) this;
		SocialCardRenderer.render(context, mouseX, mouseY, screen.width, screen.height);
	}
}
