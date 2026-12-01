package gg.striker.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class StrikerScreen extends Screen {
    private enum Tab { HOME, MUSIC, MODS }
    private Tab tab = Tab.HOME;
    private ModuleManager.Category category = ModuleManager.Category.UTILITY;
    private int panelLeft, panelTop, panelWidth = 430, panelHeight = 270;

    public StrikerScreen() {
        super(Text.literal("Striker Client"));
    }

    @Override
    protected void init() {
        clearChildren();
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;

        int navY = panelTop + 48;
        addDrawableChild(navButton("Home", Tab.HOME, panelLeft + 18, navY));
        addDrawableChild(navButton("Music", Tab.MUSIC, panelLeft + 100, navY));
        addDrawableChild(navButton("Mods", Tab.MODS, panelLeft + 182, navY));

        if (tab == Tab.MUSIC) buildMusic();
        if (tab == Tab.MODS) buildMods();
    }

    private ButtonWidget navButton(String label, Tab target, int x, int y) {
        return ButtonWidget.builder(Text.literal((tab == target ? "» " : "") + label), b -> {
            tab = target;
            init();
        }).dimensions(x, y, 76, 22).build();
    }

    private void buildMusic() {
        int x = panelLeft + 28;
        int y = panelTop + 112;
        addDrawableChild(ButtonWidget.builder(Text.literal("Previous"), b -> MediaControls.previous())
                .dimensions(x, y, 112, 28).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Play / Pause"), b -> MediaControls.playPause())
                .dimensions(x + 120, y, 132, 28).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Next"), b -> MediaControls.next())
                .dimensions(x + 260, y, 112, 28).build());
    }

    private void buildMods() {
        int x = panelLeft + 18;
        int y = panelTop + 84;
        int i = 0;
        for (ModuleManager.Category c : ModuleManager.Category.values()) {
            final ModuleManager.Category selected = c;
            addDrawableChild(ButtonWidget.builder(Text.literal((category == c ? "• " : "") + title(c)), b -> {
                category = selected;
                init();
            }).dimensions(x + i * 98, y, 94, 22).build());
            i++;
        }

        int rowY = y + 38;
        for (ModuleManager.Module module : StrikerClient.MODULES.in(category)) {
            final ModuleManager.Module selected = module;
            addDrawableChild(ButtonWidget.builder(
                    Text.literal(module.name + "  [" + (module.isEnabled() ? "ON" : "OFF") + "]"),
                    b -> {
                        selected.toggle();
                        init();
                    }).dimensions(x, rowY, 190, 24).build());
            rowY += 31;
        }
    }

    private String title(ModuleManager.Category c) {
        return switch (c) {
            case PERFORMANCE -> "Performance";
            case QOL -> "QoL";
            case UTILITY -> "Utility";
            case HUD -> "HUD";
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int l = panelLeft, t = panelTop;
        context.fill(l, t, l + panelWidth, t + panelHeight, 0xF0181B24);
        context.fill(l, t, l + panelWidth, t + 3, 0xFF55D6BE);
        context.fill(l + 12, t + 82, l + panelWidth - 12, t + 83, 0xFF343B49);
        context.drawText(textRenderer, "STRIKER", l + 20, t + 17, 0xFFFFFFFF, true);
        context.drawText(textRenderer, "P V P   C L I E N T", l + 92, t + 18, 0xFF55D6BE, false);

        if (tab == Tab.HOME) {
            context.drawText(textRenderer, "Welcome to Striker", l + 28, t + 112, 0xFFFFFFFF, false);
            context.drawText(textRenderer, "Right Shift  •  Open / close menu", l + 28, t + 137, 0xFFB6C0CE, false);
            context.drawText(textRenderer, "Client-side utilities for your own Minecraft experience.", l + 28, t + 158, 0xFFB6C0CE, false);
        } else if (tab == Tab.MUSIC) {
            context.drawText(textRenderer, "MEDIA CONTROLS", l + 28, t + 91, 0xFFFFFFFF, true);
            context.drawText(textRenderer, "Controls Spotify or your browser's active media session.", l + 28, t + 151, 0xFFB6C0CE, false);
            context.drawText(textRenderer, "Track title and playlists are not read by this version.", l + 28, t + 169, 0xFF8793A4, false);
        } else if (tab == Tab.MODS) {
            context.drawText(textRenderer, "MODULES", l + 28, t + 91, 0xFFFFFFFF, true);
            int descY = t + 226;
            context.drawText(textRenderer, "Toggle a module to enable or disable it.", l + 28, descY, 0xFF8793A4, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
