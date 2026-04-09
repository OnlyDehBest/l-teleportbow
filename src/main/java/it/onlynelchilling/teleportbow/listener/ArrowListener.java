package it.onlynelchilling.teleportbow.listener;

import it.onlynelchilling.teleportbow.util.ConfigCache;
import it.onlynelchilling.teleportbow.util.TextUtil;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ArrowListener implements Listener {

    private final Map<UUID, Long> cooldowns = new HashMap<>();
    private final Set<Arrow> trackedArrows = new HashSet<>();

    @EventHandler
    public void onBowShoot(EntityShootBowEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (!(event.getProjectile() instanceof Arrow arrow)) return;
        if (event.getBow() == null || !event.getBow().hasItemMeta()) return;

        NamespacedKey key = ConfigCache.get().getTeleportBowKey();

        if (!event.getBow().getItemMeta().getPersistentDataContainer().has(key)) return;

        arrow.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);
        trackedArrows.add(arrow);
    }

    public void tickTrailParticles() {
        if (trackedArrows.isEmpty()) return;
        ConfigCache c = ConfigCache.get();
        Iterator<Arrow> it = trackedArrows.iterator();
        while (it.hasNext()) {
            Arrow arrow = it.next();
            if (arrow.isDead() || arrow.isOnGround() || !arrow.isValid()) {
                it.remove();
                continue;
            }
            arrow.getWorld().spawnParticle(c.getTrailParticle(), arrow.getLocation(), c.getTrailParticleCount(), 0, 0, 0, 0);
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Arrow arrow)) return;

        NamespacedKey key = ConfigCache.get().getTeleportBowKey();

        if (arrow.getPersistentDataContainer().has(key)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Arrow arrow)) return;
        if (!(arrow.getShooter() instanceof Player player)) return;

        NamespacedKey key = ConfigCache.get().getTeleportBowKey();

        if (!arrow.getPersistentDataContainer().has(key)) return;

        trackedArrows.remove(arrow);

        ConfigCache cache = ConfigCache.get();

        if (cache.isRequireUsePermission() && !player.hasPermission(cache.getPermission())) {
            TextUtil.sendMessage(player, cache.getNoPermissionMessage());
            arrow.remove();
            return;
        }

        long now = System.currentTimeMillis();
        boolean bypassCooldown = cache.getCooldownBypassPermission() != null
                && !cache.getCooldownBypassPermission().isEmpty()
                && player.hasPermission(cache.getCooldownBypassPermission());

        if (!bypassCooldown && cooldowns.containsKey(player.getUniqueId())) {
            long lastUsed = cooldowns.get(player.getUniqueId());
            long remaining = ((lastUsed + cache.getCooldownMillis()) - now) / 1000;
            if (remaining > 0) {
                String msg = cache.getCooldownMessage().replace("<remaining>", String.valueOf(remaining));
                TextUtil.sendMessage(player, msg);
                arrow.remove();
                return;
            }
        }

        if (!bypassCooldown) {
            cooldowns.put(player.getUniqueId(), now);
        }

        Location teleportLocation = arrow.getLocation().clone();
        teleportLocation.setYaw(player.getLocation().getYaw());
        teleportLocation.setPitch(player.getLocation().getPitch());

        arrow.remove();

        player.teleportAsync(teleportLocation).thenAccept(success -> {
            if (!success) return;

            ConfigCache c = ConfigCache.get();
            player.getWorld().spawnParticle(c.getParticle(), teleportLocation, c.getParticleCount(), 0.5, 1, 0.5);
            player.playSound(teleportLocation, c.getSound(), c.getSoundVolume(), c.getSoundPitch());
        });
    }
}
