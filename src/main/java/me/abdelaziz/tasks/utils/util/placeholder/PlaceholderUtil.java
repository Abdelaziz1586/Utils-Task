package me.abdelaziz.tasks.utils.util.placeholder;

import me.abdelaziz.tasks.utils.Utils;
import me.abdelaziz.tasks.utils.util.config.message.MessageUtil;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public final class PlaceholderUtil {

    private PlaceholderUtil() {
    }

    public static Component replaceWithArgs(Component component, final List<Object> args, final CommandSender sender) {
        if (component == null)
            return Component.empty();

        if (args != null) {
            for (int i = 0; i < args.size() - 1; i += 2) {
                final String placeholder = "%" + args.get(i) + "%";
                final Component replacement = MessageUtil.getMINI().deserialize(String.valueOf(args.get(i + 1)));

                component = component.replaceText(
                        TextReplacementConfig.builder()
                                .matchLiteral(placeholder)
                                .replacement(replacement)
                                .build()
                );
            }
        }

        if (Utils.isPapi() && sender instanceof Player player) {
            final String serialized = MessageUtil.getMINI().serialize(component);
            return MessageUtil.getMINI().deserialize(PlaceholderAPI.setPlaceholders(player, serialized));
        }

        return component;
    }
}