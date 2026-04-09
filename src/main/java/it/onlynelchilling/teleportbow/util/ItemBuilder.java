package it.onlynelchilling.teleportbow.util;

import it.onlynelchilling.teleportbow.TeleportBow;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Objects;

public final class ItemBuilder {

    private ItemBuilder() {
    }

    public static ItemStack createTeleportBow() {
        TeleportBow plugin = TeleportBow.getInstance();
        YamlConfiguration config = plugin.getConfigFile().getConfig();
        NamespacedKey key = plugin.getTeleportBowKey();

        ItemStack bow = new ItemStack(Material.BOW);
        ItemMeta meta = bow.getItemMeta();

        meta.displayName(TextUtil.parse(config.getString("bow.name")));

        List<String> loreStrings = config.getStringList("bow.lore");
        meta.lore(loreStrings.stream().map(TextUtil::parse).filter(Objects::nonNull).toList());

        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);

        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);

        if (config.getBoolean("bow.unbreakable")) {
            meta.setUnbreakable(true);
            meta.addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
        }

        if (config.isConfigurationSection("bow.enchantments")) {
            for (String enchantName : config.getConfigurationSection("bow.enchantments").getKeys(false)) {
                Enchantment enchantment = Registry.ENCHANTMENT.get(NamespacedKey.minecraft(enchantName.toLowerCase()));
                if (enchantment != null) {
                    int level = config.getInt("bow.enchantments." + enchantName);
                    meta.addEnchant(enchantment, level, true);
                }
            }
        }

        bow.setItemMeta(meta);
        return bow;
    }

    public static ItemStack createTeleportArrow() {
        TeleportBow plugin = TeleportBow.getInstance();
        ConfigCache cache = ConfigCache.get();
        NamespacedKey key = plugin.getTeleportBowKey();

        ItemStack arrow = new ItemStack(Material.ARROW, cache.getArrowAmount());
        ItemMeta meta = arrow.getItemMeta();
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);
        arrow.setItemMeta(meta);
        return arrow;
    }
}

