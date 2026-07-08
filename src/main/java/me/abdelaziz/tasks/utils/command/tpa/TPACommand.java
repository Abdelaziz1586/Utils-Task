package me.abdelaziz.tasks.utils.command.tpa;

import me.abdelaziz.tasks.utils.util.command.TabUtil;
import me.abdelaziz.tasks.utils.util.config.LinkUtil;
import me.abdelaziz.tasks.utils.util.tpa.TPAUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.List;

public final class TPACommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        if (!(sender instanceof Player player)) {
            LinkUtil.send(sender, "commands.tpa.fail.player-only");
            return true;
        }

        if (args.length == 0) {
            LinkUtil.send(sender, "commands.tpa.fail.incomplete-args");
            return true;
        }

        final String targetName = args[0];
        final Player target = Bukkit.getPlayer(targetName);
        if (target == null) {
            LinkUtil.send(sender, "commands.tpa.fail.invalid-player", "player", targetName);
            return true;
        }

        if (target.getUniqueId().equals(player.getUniqueId())) {
            LinkUtil.send(sender, "commands.tpa.fail.invalid-target");
            return true;
        }

        if (!TPAUtil.sendRequest(player, target)) {
            LinkUtil.send(sender, "commands.tpa.fail.pending-request", "player", target.getName());
            return true;
        }

        LinkUtil.send(sender, "commands.tpa.success.sent", "player", target.getName());
        LinkUtil.send(target, "commands.tpa.success.received", "player", player.getName());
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
}