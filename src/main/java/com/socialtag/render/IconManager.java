package com.socialtag.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public class IconManager {

	public static int getTexture(Identifier id) {
		try {
			TextureManager manager = MinecraftClient.getInstance().getTextureManager();
			return manager.getTexture(id).getGlId();
		} catch (Exception e) {
			System.err.println("[SocialTag] Failed to load texture: " + id);
			return -1;
		}
	}

	public static boolean textureExists(Identifier id) {
		try {
			MinecraftClient.getInstance().getTextureManager().getTexture(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}
}
