package it.onlynelchilling.teleportbow.listener;

import it.onlynelchilling.teleportbow.util.ConfigCache;
import it.onlynelchilling.teleportbow.util.ItemBuilder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        ConfigCache cache = ConfigCache.get();
        player.getInventory().setItem(cache.getItemSlot(), ItemBuilder.createTeleportBow());
        player.getInventory().setItem(cache.getArrowSlot(), ItemBuilder.createTeleportArrow());
    }
}

