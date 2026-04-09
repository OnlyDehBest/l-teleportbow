package it.onlynelchilling.teleportbow.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextUtil {

    private static final MiniMessage MINI = MiniMessage.miniMessage();
    private static final Pattern HEX_PATTERN = Pattern.compile("&#([0-9a-fA-F]{6})");

    private TextUtil() {
    }

    public static Component parse(String text) {
        if (text == null || text.isEmpty()) return null;
        String converted = convertHexColors(text);
        return MINI.deserialize(converted)
                .decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE)
                .decorationIfAbsent(TextDecoration.BOLD, TextDecoration.State.FALSE);
    }

    public static void sendMessage(org.bukkit.command.CommandSender sender, String text) {
        if (text == null || text.isEmpty()) return;
        sender.sendMessage(parse(text));
    }

    private static String convertHexColors(String text) {
        Matcher matcher = HEX_PATTERN.matcher(text);
        StringBuilder builder = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(builder, "<#" + matcher.group(1) + ">");
        }
        matcher.appendTail(builder);
        return builder.toString();
    }
}

