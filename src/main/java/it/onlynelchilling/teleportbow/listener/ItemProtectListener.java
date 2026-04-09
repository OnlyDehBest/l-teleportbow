package it.onlynelchilling.teleportbow.listener;

import it.onlynelchilling.teleportbow.util.ConfigCache;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

public class ItemProtectListener implements Listener {

    private boolean isProtectedItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        NamespacedKey key = ConfigCache.get().getTeleportBowKey();
        return item.getItemMeta().getPersistentDataContainer().has(key);
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (isProtectedItem(event.getItemDrop().getItemStack())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (isProtectedItem(event.getCurrentItem()) || isProtectedItem(event.getCursor())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (isProtectedItem(event.getOldCursor())) {
            event.setCancelled(true);
        }
    }
}

