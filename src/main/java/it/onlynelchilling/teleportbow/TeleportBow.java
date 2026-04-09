package it.onlynelchilling.teleportbow;

import co.aikar.commands.PaperCommandManager;
import it.onlynelchilling.teleportbow.command.TeleportBowCommand;
import it.onlynelchilling.teleportbow.listener.ArrowListener;
import it.onlynelchilling.teleportbow.listener.ItemProtectListener;
import it.onlynelchilling.teleportbow.listener.JoinListener;
import it.onlynelchilling.teleportbow.util.ConfigCache;
import it.onlynelchilling.teleportbow.util.ConfigFile;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class TeleportBow extends JavaPlugin {

    private static TeleportBow instance;
    private NamespacedKey teleportBowKey;
    private ConfigFile configFile;

    @Override
    public void onEnable() {
        instance = this;
        teleportBowKey = new NamespacedKey(this, "teleport_bow");
        configFile = new ConfigFile(this, "config");
        ConfigCache.reload(configFile);

        PaperCommandManager commandManager = new PaperCommandManager(this);
        commandManager.registerCommand(new TeleportBowCommand());

        ArrowListener arrowListener = new ArrowListener();
        getServer().getPluginManager().registerEvents(arrowListener, this);
        getServer().getPluginManager().registerEvents(new JoinListener(), this);
        getServer().getPluginManager().registerEvents(new ItemProtectListener(), this);

        getServer().getScheduler().runTaskTimer(this, arrowListener::tickTrailParticles, 0L, 1L);
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    public static TeleportBow getInstance() {
        return instance;
    }

    public NamespacedKey getTeleportBowKey() {
        return teleportBowKey;
    }

    public ConfigFile getConfigFile() {
        return configFile;
    }
}
