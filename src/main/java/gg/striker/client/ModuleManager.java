package gg.striker.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

import java.util.*;

public final class ModuleManager {
    public enum Category { PERFORMANCE, QOL, UTILITY, HUD }

    public static final class Module {
        public final String name;
        public final String description;
        public final Category category;
        private boolean enabled;

        Module(String name, String description, Category category, boolean enabled) {
            this.name = name;
            this.description = description;
            this.category = category;
            this.enabled = enabled;
        }
        public boolean isEnabled() { return enabled; }
        public void toggle() { enabled = !enabled; }
        public void setEnabled(boolean value) { enabled = value; }
    }

    private final List<Module> modules = new ArrayList<>();
    private double previousGamma = 1.0;
    private boolean gammaCaptured = false;

    public ModuleManager() {
        modules.add(new Module("Fullbright", "Brightens dark areas using the client gamma option.", Category.UTILITY, false));
        modules.add(new Module("Auto Sprint", "Automatically sprint while moving forward.", Category.QOL, false));
        modules.add(new Module("Reduced Particles", "Reserved toggle for a future particle profile.", Category.PERFORMANCE, false));
        modules.add(new Module("Coordinates", "Reserved toggle for a compact coordinates HUD.", Category.HUD, false));
        modules.add(new Module("FPS Display", "Reserved toggle for an FPS counter.", Category.HUD, false));
    }

    public List<Module> all() { return Collections.unmodifiableList(modules); }
    public List<Module> in(Category category) {
        return modules.stream().filter(m -> m.category == category).toList();
    }

    public void tick(MinecraftClient client) {
        if (client == null || client.options == null) return;
        Module fullbright = find("Fullbright");
        if (fullbright != null) {
            if (fullbright.isEnabled()) {
                if (!gammaCaptured) {
                    previousGamma = client.options.getGamma().getValue();
                    gammaCaptured = true;
                }
                client.options.getGamma().setValue(16.0);
            } else if (gammaCaptured) {
                client.options.getGamma().setValue(previousGamma);
                gammaCaptured = false;
            }
        }

        Module sprint = find("Auto Sprint");
        ClientPlayerEntity player = client.player;
        if (sprint != null && sprint.isEnabled() && player != null
                && client.options.forwardKey.isPressed()
                && !player.isSneaking() && player.getHungerManager().getFoodLevel() > 6) {
            player.setSprinting(true);
        }
    }

    private Module find(String name) {
        return modules.stream().filter(m -> m.name.equals(name)).findFirst().orElse(null);
    }
}
