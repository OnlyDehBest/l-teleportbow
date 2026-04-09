package it.onlynelchilling.teleportbow.util;

import it.onlynelchilling.teleportbow.TeleportBow;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;

public final class ConfigCache {

    private NamespacedKey teleportBowKey;
    private String permission;
    private boolean requireUsePermission;
    private String reloadPermission;
    private long cooldownMillis;
    private Particle particle;
    private int particleCount;
    private Particle trailParticle;
    private int trailParticleCount;
    private Sound sound;
    private float soundVolume;
    private float soundPitch;
    private int itemSlot;
    private int arrowSlot;
    private int arrowAmount;
    private String bowName;
    private boolean unbreakable;
    private String cooldownMessage;
    private String noPermissionMessage;
    private String reloadMessage;
    private String cooldownBypassPermission;

    private static ConfigCache instance;

    private ConfigCache() {
    }

    public static ConfigCache get() {
        return instance;
    }

    public static void reload(ConfigFile configFile) {
        YamlConfiguration config = configFile.getConfig();
        ConfigCache cache = new ConfigCache();

        cache.teleportBowKey = TeleportBow.getInstance().getTeleportBowKey();
        cache.permission = config.getString("permissions.use");
        cache.requireUsePermission = config.getBoolean("permissions.require-use");
        cache.reloadPermission = config.getString("permissions.reload");
        cache.cooldownBypassPermission = config.getString("permissions.cooldown-bypass");
        cache.cooldownMillis = config.getLong("teleport.cooldown-seconds") * 1000;
        cache.itemSlot = config.getInt("bow.item-slot");
        cache.bowName = config.getString("bow.name");
        cache.unbreakable = config.getBoolean("bow.unbreakable");
        cache.cooldownMessage = config.getString("messages.cooldown");
        cache.noPermissionMessage = config.getString("messages.no-permission");
        cache.reloadMessage = config.getString("messages.reload");
        cache.particleCount = config.getInt("teleport.particle-count");
        cache.trailParticleCount = config.getInt("arrow.trail-particle-count");
        cache.arrowSlot = config.getInt("arrow.item-slot");
        cache.arrowAmount = config.getInt("arrow.amount");
        cache.soundVolume = (float) config.getDouble("teleport.sound-volume");
        cache.soundPitch = (float) config.getDouble("teleport.sound-pitch");

        try {
            cache.particle = Particle.valueOf(config.getString("teleport.particle"));
        } catch (IllegalArgumentException e) {
            cache.particle = Particle.PORTAL;
        }

        try {
            cache.trailParticle = Particle.valueOf(config.getString("arrow.trail-particle"));
        } catch (IllegalArgumentException e) {
            cache.trailParticle = Particle.FLAME;
        }

        try {
            cache.sound = Sound.valueOf(config.getString("teleport.sound"));
        } catch (IllegalArgumentException e) {
            cache.sound = Sound.ENTITY_ENDERMAN_TELEPORT;
        }

        instance = cache;
    }

    public NamespacedKey getTeleportBowKey() {
        return teleportBowKey;
    }

    public String getPermission() {
        return permission;
    }

    public boolean isRequireUsePermission() {
        return requireUsePermission;
    }

    public String getReloadPermission() {
        return reloadPermission;
    }

    public long getCooldownMillis() {
        return cooldownMillis;
    }

    public Particle getParticle() {
        return particle;
    }

    public int getParticleCount() {
        return particleCount;
    }

    public Particle getTrailParticle() {
        return trailParticle;
    }

    public int getTrailParticleCount() {
        return trailParticleCount;
    }

    public Sound getSound() {
        return sound;
    }

    public float getSoundVolume() {
        return soundVolume;
    }

    public float getSoundPitch() {
        return soundPitch;
    }

    public int getItemSlot() {
        return itemSlot;
    }

    public int getArrowSlot() {
        return arrowSlot;
    }

    public int getArrowAmount() {
        return arrowAmount;
    }

    public String getBowName() {
        return bowName;
    }

    public boolean isUnbreakable() {
        return unbreakable;
    }

    public String getCooldownMessage() {
        return cooldownMessage;
    }

    public String getNoPermissionMessage() {
        return noPermissionMessage;
    }

    public String getReloadMessage() {
        return reloadMessage;
    }

    public String getCooldownBypassPermission() {
        return cooldownBypassPermission;
    }
}

