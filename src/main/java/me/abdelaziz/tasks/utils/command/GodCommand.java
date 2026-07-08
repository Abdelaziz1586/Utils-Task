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

public final class GodCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NonNull final String @NonNull[] args
    ) {
        final Player target = resolveTarget(sender, args);
        if (target == null) {
            if (args.length == 0)
                LinkUtil.send(sender, "commands.god.fail.player-only");
            else
                LinkUtil.send(sender, "commands.god.fail.invalid-player", "player", args[0]);

            return true;
        }

        final boolean enabled = !target.isInvulnerable();
        target.setInvulnerable(enabled);

        final String base = "commands.god.success." + (enabled ? "enabled" : "disabled");
        if (target.getUniqueId().equals(senderUniqueId(sender))) {
            LinkUtil.send(target, base + ".self");
            return true;
        }

        LinkUtil.send(sender, base + ".other", "player", target.getName());
        LinkUtil.send(target, base + ".self");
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

    private static java.util.UUID senderUniqueId(final CommandSender sender) {
        return sender instanceof Player player ? player.getUniqueId() : null;
    }
}