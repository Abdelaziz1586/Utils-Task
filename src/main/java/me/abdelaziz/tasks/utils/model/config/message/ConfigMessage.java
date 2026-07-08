package me.abdelaziz.tasks.utils.model.config.message;

import me.abdelaziz.tasks.utils.util.placeholder.PlaceholderUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.title.Title;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.List;

public final class ConfigMessage {

    private static final MiniMessage MINI = MiniMessage.miniMessage();

    private final Component chat;
    private final int stay, fadeIn, fadeOut;
    private final Component actionbar, title, subtitle;

    public ConfigMessage(final String chat, final Component prefix) {
        this.chat = chat == null ? null : MINI.deserialize(chat.replace("%prefix%", MINI.serialize(prefix)));

        stay = fadeIn = fadeOut = 0;
        actionbar = title = subtitle = null;
    }

    public ConfigMessage(final List<String> chat, final Component prefix) {
        this.chat = MINI.deserialize(String.join("\n", chat).replace("%prefix%", MINI.serialize(prefix)));

        stay = fadeIn = fadeOut = 0;
        actionbar = title = subtitle = null;
    }

    public ConfigMessage(final ConfigurationSection section, final Component prefix) {
        final String serializedPrefix = MINI.serialize(prefix);

        final String finalChat = section.isList("chat")
                ? String.join("\n", section.getStringList("chat"))
                : section.getString("chat");

        chat = finalChat == null
                ? null
                : MINI.deserialize(finalChat.replace("%prefix%", serializedPrefix));

        final String finalActionbar = section.getString("actionbar");
        actionbar = finalActionbar == null
                ? null
                : MINI.deserialize(finalActionbar.replace("%prefix%", serializedPrefix));

        final ConfigurationSection titleSection = section.getConfigurationSection("title-screen");
        if (titleSection == null) {
            title = subtitle = null;
            fadeIn = fadeOut = stay = 0;
            return;
        }

        final String finalTitle = titleSection.getString("title");
        final String finalSubtitle = titleSection.getString("subtitle");

        title = finalTitle == null
                ? null
                : MINI.deserialize(finalTitle.replace("%prefix%", serializedPrefix));

        subtitle = finalSubtitle == null
                ? null
                : MINI.deserialize(finalSubtitle.replace("%prefix%", serializedPrefix));

        stay = titleSection.getInt("stay");
        fadeIn = titleSection.getInt("fadeIn");
        fadeOut = titleSection.getInt("fadeOut");
    }

    public void send(final CommandSender sender, final List<Object> args) {
        if (!(sender instanceof Player player)) {
            if (chat != null)
                sender.sendMessage(MINI.serialize(PlaceholderUtil.replaceWithArgs(chat, args, sender)));

            return;
        }

        if (chat != null)
            player.sendMessage(PlaceholderUtil.replaceWithArgs(chat, args, sender));

        if (actionbar != null)
            player.sendActionBar(PlaceholderUtil.replaceWithArgs(actionbar, args, sender));

        if (title == null && subtitle == null) return;

        player.showTitle(
                Title.title(
                        title == null ? Component.empty() : PlaceholderUtil.replaceWithArgs(title, args, sender),
                        subtitle == null ? Component.empty() : PlaceholderUtil.replaceWithArgs(subtitle, args, sender),
                        Title.Times.times(
                                Duration.ofMillis(fadeIn * 50L),
                                Duration.ofMillis(stay * 50L),
                                Duration.ofMillis(fadeOut * 50L)
                        )
                )
        );
    }
}