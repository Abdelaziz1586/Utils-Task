package me.abdelaziz.tasks.utils.command;

import me.abdelaziz.tasks.utils.util.config.LinkUtil;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public final class FixCommand implements CommandExecutor {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        if (!(sender instanceof Player player)) {
            LinkUtil.send(sender, "commands.fix.fail.player-only");
            return true;
        }

        final ItemStack item = player.getInventory().getItemInMainHand();
        if (item.getType() == Material.AIR) {
            LinkUtil.send(sender, "commands.fix.fail.empty-hand");
            return true;
        }

        if (item.getType().getMaxDurability() <= 0) {
            LinkUtil.send(sender, "commands.fix.fail.not-damageable", "item", toTitleCase(item.getType().name()));
            return true;
        }

        final ItemMeta meta = item.getItemMeta();
        if (!(meta instanceof Damageable damageable) || !damageable.hasDamage()) {
            LinkUtil.send(sender, "commands.fix.fail.not-damaged", "item", toTitleCase(item.getType().name()));
            return true;
        }

        damageable.setDamage(0);
        item.setItemMeta(meta);

        LinkUtil.send(sender, "commands.fix.success", "item", toTitleCase(item.getType().name()));
        return true;
    }

    private static String toTitleCase(final String text) {
        final String[] words = text.toLowerCase(Locale.ROOT).split("_");
        final StringBuilder builder = new StringBuilder();

        for (final String word : words) {
            if (!word.isEmpty())
                builder.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(' ');
        }

        return builder.toString().trim();
    }
}