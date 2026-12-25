package dev.legitscaffold;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class ScaffoldSettingsScreen extends Screen {
    public ScaffoldSettingsScreen() { super(Text.literal("LegitScaffold")); }

    @Override
    protected void init() {
        int x = width / 2 - 100, y = height / 2 - 10;
        addDrawableChild(ButtonWidget.builder(toggleText(), button -> {
            LegitScaffoldClient.buildAssistEnabled = !LegitScaffoldClient.buildAssistEnabled;
            button.setMessage(toggleText());
        }).dimensions(x, y, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> close())
                .dimensions(x, y + 28, 200, 20).build());
    }

    private Text toggleText() {
        return Text.literal("Build assist: " + (LegitScaffoldClient.buildAssistEnabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 42, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("X opens menu. Place blocks with normal right-click."),
                width / 2, height / 2 + 54, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
