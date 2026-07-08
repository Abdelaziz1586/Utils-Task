package me.abdelaziz.tasks.utils.util.config.message;

import me.abdelaziz.tasks.utils.Utils;
import me.abdelaziz.tasks.utils.model.config.message.ConfigMessage;
import me.abdelaziz.tasks.utils.util.resource.ResourceUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class MessageUtil {

    private static Component prefix;
    private static FileConfiguration config;
    private static final MiniMessage MINI = MiniMessage.miniMessage();
    private static final Map<String, ConfigMessage> cache = new ConcurrentHashMap<>();
    private static final File file = new File(Utils.getInstance().getDataFolder(), "messages.yml");

    private MessageUtil() {
    }

    public static void load() {
        cache.clear();

        ResourceUtil.createIfNotExists("messages.yml", file);
        config = YamlConfiguration.loadConfiguration(file);

        prefix = MINI.deserialize(
                config.getString("prefix", "<gray>[<yellow>PillarsOfFortune<gray>]")
        );
    }

    public static void sendMessage(final CommandSender sender, final String key) {
        sendMessage(sender, key, Collections.emptyList());
    }

    public static void sendMessage(final CommandSender sender, final String key, final Object... args) {
        sendMessage(sender, key, List.of(args));
    }

    public static void sendMessage(final CommandSender sender, final String key, final List<Object> args) {
        Optional.ofNullable(getConfigMessage(key))
                .ifPresent(m -> m.send(sender, args));
    }

    public static void clearCache() {
        cache.clear();

        prefix = null;
        config = null;
    }

    private static ConfigMessage getConfigMessage(final String key) {
        return cache.computeIfAbsent(key, k -> {
            if (config.isConfigurationSection(k))
                return new ConfigMessage(Objects.requireNonNull(config.getConfigurationSection(k)), prefix);

            if (config.isList(k))
                return new ConfigMessage(config.getStringList(k), prefix);

            if (config.isString(k))
                return new ConfigMessage(config.getString(k), prefix);

            return null;
        });
    }

    public static MiniMessage getMINI() {
        return MINI;
    }
}