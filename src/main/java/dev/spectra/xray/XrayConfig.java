package dev.spectra.xray;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;

public final class XrayConfig {
    public static boolean enabled = false;
    public static int range = 128;
    public static boolean showAncientDebris = true;
    public static boolean showAllOres = true;
    public static boolean showAmethyst = true;
    private static final Path FILE = Path.of("config", "spectra-xray.properties");
    private static final Set<Block> ORES = new LinkedHashSet<>();

    private XrayConfig() {}

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                var p = new java.util.Properties();
                try (var in = Files.newInputStream(FILE)) { p.load(in); }
                range = clamp(Integer.parseInt(p.getProperty("range", "128")), 16, 512);
                showAncientDebris = Boolean.parseBoolean(p.getProperty("ancientDebris", "true"));
                showAllOres = Boolean.parseBoolean(p.getProperty("allOres", "true"));
                showAmethyst = Boolean.parseBoolean(p.getProperty("amethyst", "true"));
            }
        } catch (Exception ignored) { range = 128; }
        rebuildOreSet();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            var p = new java.util.Properties();
            p.setProperty("range", Integer.toString(range));
            p.setProperty("ancientDebris", Boolean.toString(showAncientDebris));
            p.setProperty("allOres", Boolean.toString(showAllOres));
            p.setProperty("amethyst", Boolean.toString(showAmethyst));
            try (var out = Files.newOutputStream(FILE)) { p.store(out, "Spectra X-Ray settings"); }
        } catch (IOException ignored) {}
    }

    private static void rebuildOreSet() {
        ORES.clear();
        for (var entry : Registries.BLOCK.getEntrySet()) {
            Identifier id = entry.getKey().getValue();
            String path = id.getPath();
            if (showAllOres && path.endsWith("_ore")) ORES.add(entry.getValue());
            if (showAncientDebris && entry.getValue() == Blocks.ANCIENT_DEBRIS) ORES.add(entry.getValue());
            if (showAmethyst && (entry.getValue() == Blocks.AMETHYST_BLOCK || entry.getValue() == Blocks.BUDDING_AMETHYST)) ORES.add(entry.getValue());
        }
    }

    public static boolean isOre(Block block) { return ORES.contains(block); }
    public static void refreshOres() { rebuildOreSet(); }
    public static int clamp(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
}
