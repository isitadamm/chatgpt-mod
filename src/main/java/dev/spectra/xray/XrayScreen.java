package dev.spectra.xray;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public class XrayScreen extends Screen {
    private final Screen parent;
    private int panelLeft, panelTop, panelWidth = 360, panelHeight = 330;

    public XrayScreen(Screen parent) { super(Text.literal("Spectra X-Ray")); this.parent = parent; }

    @Override protected void init() {
        panelLeft = (width - panelWidth) / 2; panelTop = (height - panelHeight) / 2;
        int x = panelLeft + 26, w = panelWidth - 52, y = panelTop + 111;
        addDrawableChild(ButtonWidget.builder(toggleText(), b -> { XrayConfig.enabled = !XrayConfig.enabled; b.setMessage(toggleText()); reload(); }).dimensions(x, y, w, 26).build());
        addDrawableChild(new RangeSlider(x, y + 40, w));
        addDrawableChild(ButtonWidget.builder(oreText(), b -> { XrayConfig.showAllOres = !XrayConfig.showAllOres; XrayConfig.refreshOres(); b.setMessage(oreText()); reload(); }).dimensions(x, y + 120, w, 25).build());
        addDrawableChild(ButtonWidget.builder(debrisText(), b -> { XrayConfig.showAncientDebris = !XrayConfig.showAncientDebris; XrayConfig.refreshOres(); b.setMessage(debrisText()); reload(); }).dimensions(x, y + 153, w, 25).build());
        addDrawableChild(ButtonWidget.builder(amethystText(), b -> { XrayConfig.showAmethyst = !XrayConfig.showAmethyst; XrayConfig.refreshOres(); b.setMessage(amethystText()); reload(); }).dimensions(x, y + 186, w, 25).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("DONE"), b -> close()).dimensions(x, y + 235, w, 28).build());
    }

    private Text toggleText() { return Text.literal("X-RAY      " + (XrayConfig.enabled ? "● ACTIVE" : "○ DISABLED")); }
    private Text oreText() { return Text.literal("Standard ores      " + (XrayConfig.showAllOres ? "ON" : "OFF")); }
    private Text debrisText() { return Text.literal("Ancient debris      " + (XrayConfig.showAncientDebris ? "ON" : "OFF")); }
    private Text amethystText() { return Text.literal("Amethyst      " + (XrayConfig.showAmethyst ? "ON" : "OFF")); }
    private void reload() { if (client != null && client.worldRenderer != null) client.worldRenderer.reload(); }

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int l = panelLeft, t = panelTop, r = l + panelWidth, b = t + panelHeight;
        context.fill(l - 1, t - 1, r + 1, b + 1, 0xFF48D9D0);
        context.fill(l, t, r, b, 0xF20B1020);
        context.fill(l, t, r, t + 4, 0xFF4DE1D2);
        context.drawTextWithShadow(textRenderer, "S P E C T R A", l + 26, t + 22, 0xFF6BE8DD);
        context.drawTextWithShadow(textRenderer, "X-RAY CONTROL", l + 26, t + 46, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, "CLIENT VISIBILITY  /  1.21.11", l + 26, t + 66, 0xFF8190AA);
        context.fill(l + 26, t + 92, r - 26, t + 93, 0xFF263348);
        context.drawTextWithShadow(textRenderer, "RANGE & FILTERS", l + 26, t + 99, 0xFF6BE8DD);
        context.drawTextWithShadow(textRenderer, "Only chunks sent by the server can be shown.", l + 26, b - 25, 0xFF8190AA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public void close() { XrayConfig.save(); if (client != null) client.setScreen(parent); }

    private static class RangeSlider extends SliderWidget {
        RangeSlider(int x, int y, int width) { super(x, y, width, 20, Text.literal("Render range: " + XrayConfig.range + " blocks"), (XrayConfig.range - 16) / 496.0); }
        @Override protected void updateMessage() { setMessage(Text.literal("Render range: " + XrayConfig.range + " blocks")); }
        @Override protected void applyValue() { XrayConfig.range = 16 + (int)Math.round(value * 496.0); }
    }
}
