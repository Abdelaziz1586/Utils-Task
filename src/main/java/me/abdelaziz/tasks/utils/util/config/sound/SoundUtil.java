package me.abdelaziz.tasks.utils.util.config.sound;

import me.abdelaziz.tasks.utils.Utils;
import me.abdelaziz.tasks.utils.model.config.sound.ConfigSound;
import me.abdelaziz.tasks.utils.util.resource.ResourceUtil;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class SoundUtil {

    private static FileConfiguration config;
    private static final Map<String, ConfigSound> cache = new ConcurrentHashMap<>();
    private static final File file = new File(Utils.getInstance().getDataFolder(), "sounds.yml");

    private SoundUtil() {
    }

    public static void load() {
        cache.clear();

        ResourceUtil.createIfNotExists("sounds.yml", file);
        config = YamlConfiguration.loadConfiguration(file);
    }

    public static void playSound(final Player player, final String key) {
        Optional.ofNullable(getConfigSound(key))
                .ifPresent(s -> s.play(player));
    }

    public static void clearCache() {
        cache.clear();
        config = null;
    }

    private static ConfigSound getConfigSound(final String key) {
        return cache.computeIfAbsent(key, k -> {
            if (config.isConfigurationSection(k))
                return new ConfigSound(Objects.requireNonNull(config.getConfigurationSection(k)));

            if (config.isString(k))
                return new ConfigSound(config.getString(k));

            return null;
        });
    }

}
