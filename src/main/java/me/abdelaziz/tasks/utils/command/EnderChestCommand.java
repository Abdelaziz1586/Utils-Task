package me.abdelaziz.tasks.utils.command;

import me.abdelaziz.tasks.utils.util.command.TabUtil;
import me.abdelaziz.tasks.utils.util.config.LinkUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Locale;

public final class EnderChestCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        if (!(sender instanceof Player player)) {
            LinkUtil.send(sender, "commands.enderchest.fail.player-only");
            return true;
        }

        final Player target = resolveTarget(sender, args);
        if (target == null) {
            LinkUtil.send(sender, "commands.enderchest.fail.invalid-player", "player", args[0]);
            return true;
        }

        player.openInventory(target.getEnderChest());
        LinkUtil.send(sender, "commands.enderchest.success", "player", target.getName());
        return true;
    }

    @Override
    public @NonNull List<String> onTabComplete(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        return args.length == 1
                ? TabUtil.getSuggestion(args[0], Bukkit.getOnlinePlayers().stream().map(Player::getName).toList())
                : List.of();
    }

    private static Player resolveTarget(final CommandSender sender, final String[] args) {
        if (args.length == 0)
            return sender instanceof Player player ? player : null;

        return Bukkit.getPlayer(args[0]);
    }
}
