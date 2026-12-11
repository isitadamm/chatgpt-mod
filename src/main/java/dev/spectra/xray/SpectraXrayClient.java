package dev.spectra.xray;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class SpectraXrayClient implements ClientModInitializer {
    public static KeyBinding toggleKey;
    public static KeyBinding settingsKey;

    @Override public void onInitializeClient() {
        XrayConfig.load();
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.spectra_xray.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_X, KeyBinding.Category.MISC));
        settingsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.spectra_xray.settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                XrayConfig.enabled = !XrayConfig.enabled;
                if (client.player != null) client.player.sendMessage(Text.literal("§8[§bSpectra§8] §fX-Ray " + (XrayConfig.enabled ? "§aON" : "§cOFF")), true);
                if (client.worldRenderer != null) client.worldRenderer.reload();
            }
            while (settingsKey.wasPressed()) if (client.player != null) client.setScreen(new XrayScreen(client.currentScreen));
        });
    }
}
