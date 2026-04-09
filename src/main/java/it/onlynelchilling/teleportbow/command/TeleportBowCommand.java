package it.onlynelchilling.teleportbow.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import it.onlynelchilling.teleportbow.TeleportBow;
import it.onlynelchilling.teleportbow.util.ConfigCache;
import it.onlynelchilling.teleportbow.util.ConfigFile;
import it.onlynelchilling.teleportbow.util.TextUtil;
import org.bukkit.command.CommandSender;

@CommandAlias("teleportbow|tpbow")
public class TeleportBowCommand extends BaseCommand {

    @Subcommand("reload")
    @CommandPermission("teleportbow.reload")
    public void onReload(CommandSender sender) {
        ConfigFile configFile = TeleportBow.getInstance().getConfigFile();
        configFile.reload();
        ConfigCache.reload(configFile);
        TextUtil.sendMessage(sender, ConfigCache.get().getReloadMessage());
    }
}
