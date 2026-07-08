package me.abdelaziz.tasks.utils.util.config;

import me.abdelaziz.tasks.utils.util.config.message.MessageUtil;
import me.abdelaziz.tasks.utils.util.config.sound.SoundUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class LinkUtil {

    private LinkUtil() {
    }

    public static void send(final CommandSender sender, final String key, final Object... args) {
        MessageUtil.sendMessage(sender, key, args);
        if (sender instanceof Player player)
            SoundUtil.playSound(player, key);
    }

}
