package com.socialtag.render;

import com.socialtag.config.SocialTagConfig;
import com.socialtag.util.StreamingDetector;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class SocialCardRenderer {

	private static final int CARD_WIDTH = 140;
	private static final int CARD_HEIGHT = 50;
	private static final int ICON_SIZE = 32;
	private static final int PADDING = 8;
	private static final int BORDER_RADIUS = 8;

	private static long lastClickTime = 0;
	private static boolean wasHovering = false;
	private static float hoverAnimation = 0.0f;

	public static void render(DrawContext context, int mouseX, int mouseY, int screenWidth, int screenHeight) {
		if (!SocialTagConfig.enabled) {
			return;
		}

		if (SocialTagConfig.hideWhileStreaming && StreamingDetector.isStreaming()) {
			return;
		}

		int x = SocialTagConfig.posX;
		int y = SocialTagConfig.posY;
		float scale = SocialTagConfig.scale;

		int scaledWidth = (int) (CARD_WIDTH * scale);
		int scaledHeight = (int) (CARD_HEIGHT * scale);

		boolean isHovering = mouseX >= x && mouseX < x + scaledWidth &&
			mouseY >= y && mouseY < y + scaledHeight;

		float targetHover = isHovering ? 1.0f : 0.0f;
		hoverAnimation = MathHelper.lerp(0.1f, hoverAnimation, targetHover);

		renderCard(context, x, y, scale, isHovering);

		handleMouseInteraction(mouseX, mouseY, x, y, scaledWidth, scaledHeight);

		wasHovering = isHovering;
	}

	private static void renderCard(DrawContext context, int x, int y, float scale, boolean isHovering) {
		context.getMatrices().push();
		context.getMatrices().translate(x, y, 0);
		context.getMatrices().scale(scale, scale, 1.0f);

		int shadowOffset = (int) (2 * hoverAnimation);

		drawShadow(context, shadowOffset);

		int cardColor = SocialTagConfig.cardColor;
		float alpha = 0.9f + (0.1f * hoverAnimation);
		int bgColor = (int) (0xFF000000 | (cardColor & 0x00FFFFFF));

		context.fill(0, 0, CARD_WIDTH, CARD_HEIGHT, bgColor);

		drawIcon(context);

		drawUsername(context);

		if (SocialTagConfig.isVerified) {
			drawVerifiedBadge(context);
		}

		int borderColor = isHovering ? 0xFFFFFFFF : 0xFF888888;
		context.getMatrices().translate(0, 0, 0.1f);
		drawBorder(context, borderColor);

		context.getMatrices().pop();
	}

	private static void drawShadow(DrawContext context, int offset) {
		int shadowAlpha = (int) (40 * (1.0f - hoverAnimation * 0.5f));
		context.fill(-2, -2 + offset, CARD_WIDTH + 2, CARD_HEIGHT + 2 + offset,
			(shadowAlpha << 24) | 0x000000);
	}

	private static void drawIcon(DrawContext context) {
		int iconColor = SocialTagConfig.cardColor;
		int r = ((iconColor >> 16) & 0xFF);
		int g = ((iconColor >> 8) & 0xFF);
		int b = (iconColor & 0xFF);
		int lightColor = (int) ((255 << 24) | ((Math.min(r + 50, 255)) << 16) | ((Math.min(g + 50, 255)) << 8) | (Math.min(b + 50, 255)));

		context.fill(PADDING, PADDING, PADDING + 16, PADDING + 16, lightColor);

		TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;
		String platformChar = SocialTagConfig.platform.id.substring(0, 1).toUpperCase();
		context.drawText(textRenderer, platformChar, PADDING + 6, PADDING + 4, 0xFFFFFF, false);
	}

	private static void drawUsername(DrawContext context) {
		TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;
		String displayText = SocialTagConfig.platform.id.equals("twitter") ? "@" + SocialTagConfig.username : SocialTagConfig.username;

		if (displayText.length() > 15) {
			displayText = displayText.substring(0, 12) + "...";
		}

		context.drawText(textRenderer, displayText,
			PADDING + 16 + PADDING, PADDING + 4,
			0xFFFFFF, false);
	}

	private static void drawVerifiedBadge(DrawContext context) {
		int badgeX = CARD_WIDTH - 16;
		int badgeY = CARD_HEIGHT - 12;

		context.fill(badgeX, badgeY, badgeX + 10, badgeY + 10, 0xFF1DA1F2);

		TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;
		context.drawText(textRenderer, "\u2713", badgeX + 2, badgeY + 1, 0xFFFFFF, false);
	}

	private static void drawBorder(DrawContext context, int color) {
		int thickness = 1;
		context.fill(0, 0, CARD_WIDTH, thickness, color);
		context.fill(0, CARD_HEIGHT - thickness, CARD_WIDTH, CARD_HEIGHT, color);
		context.fill(0, 0, thickness, CARD_HEIGHT, color);
		context.fill(CARD_WIDTH - thickness, 0, CARD_WIDTH, CARD_HEIGHT, color);
	}

	private static void handleMouseInteraction(int mouseX, int mouseY, int cardX, int cardY, int width, int height) {
		if (isMouseOverCard(mouseX, mouseY, cardX, cardY, width, height)) {
			boolean altHeld = GLFW.glfwGetKey(MinecraftClient.getInstance().getWindow().getHandle(), GLFW.GLFW_KEY_LEFT_ALT) == GLFW.GLFW_PRESS;

			if (altHeld && GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS) {
				if (!SocialTagConfig.isDragging) {
					SocialTagConfig.isDragging = true;
					SocialTagConfig.dragOffsetX = mouseX - cardX;
					SocialTagConfig.dragOffsetY = mouseY - cardY;
				}
			} else if (SocialTagConfig.isDragging && GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_RELEASE) {
				SocialTagConfig.isDragging = false;
				SocialTagConfig.save();
			}
		}

		if (SocialTagConfig.isDragging) {
			SocialTagConfig.posX = mouseX - SocialTagConfig.dragOffsetX;
			SocialTagConfig.posY = mouseY - SocialTagConfig.dragOffsetY;
		}
	}

	private static boolean isMouseOverCard(int mouseX, int mouseY, int cardX, int cardY, int width, int height) {
		return mouseX >= cardX && mouseX < cardX + width &&
			mouseY >= cardY && mouseY < cardY + height;
	}

	public static void copyUsernameToClipboard() {
		String username = SocialTagConfig.platform.id.equals("twitter") ? "@" + SocialTagConfig.username : SocialTagConfig.username;
		MinecraftClient client = MinecraftClient.getInstance();
		if (client != null) {
			client.keyboard.setClipboard(username);
		}
	}
}
