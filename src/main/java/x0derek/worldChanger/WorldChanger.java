package x0derek.worldChanger;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class WorldChanger extends JavaPlugin {

    @Override
    public void onEnable() {
        Objects.requireNonNull(getCommand("world")).setExecutor(new WorldCommand());
        Objects.requireNonNull(getCommand("world")).setTabCompleter(new WorldCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
