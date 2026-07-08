package me.abdelaziz.tasks.utils.model.config.sound;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public final class ConfigSound {

    private final Sound sound;

    public ConfigSound(final String sound) {
        this(sound, 1F, 1F);
    }

    public ConfigSound(final ConfigurationSection section) {
        this(
                section == null ? null : section.getString("name"),
                section == null ? 1F : (float) section.getDouble("volume", 1F),
                section == null ? 1F : (float) section.getDouble("pitch", 1F)
        );
    }

    private ConfigSound(final String sound, final float volume, final float pitch) {
        this.sound = sound == null || sound.isBlank()
                ? null
                : Sound.sound(Key.key(sound), Sound.Source.MASTER, volume, pitch);
    }

    public void play(final Player player) {
        if (sound != null)
            player.playSound(sound);
    }
}