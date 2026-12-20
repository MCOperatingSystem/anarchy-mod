package net.kinggregv.anarchy;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Anarchy Mod's settings, from Mod Menu. */
public final class AnarchyScreen extends Screen {
	private final Screen parent;

	public AnarchyScreen(Screen parent) {
		super(Component.translatable("anarchy.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int w = 310;
		int left = (width - w) / 2;
		int y = height / 2 - 50;
		int titleWidth = font.width(getTitle());
		addRenderableWidget(new StringWidget((width - titleWidth) / 2, y, titleWidth, 12, getTitle(), font));
		addRenderableWidget(CycleButton.onOffBuilder(AnarchyClient.enabled())
			.create(left, y + 20, w, 20, Component.translatable("anarchy.enabled"), (b, v) -> AnarchyClient.setEnabled(v)));
		MultiLineTextWidget explain = new MultiLineTextWidget(Component.translatable("anarchy.explain"), font);
		explain.setMaxWidth(w);
		explain.setPosition(left, y + 48);
		addRenderableWidget(explain);
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
			.bounds(left, y + 90, w, 20).build());
	}

	@Override
	public void onClose() {
		if (minecraft != null) AnarchyClient.setScreen(minecraft, parent);
	}
}
