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

public final class TPAAcceptCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        if (!(sender instanceof Player player)) {
            LinkUtil.send(sender, "commands.tpaaccept.fail.player-only");
            return true;
        }

        final TPAUtil.Request pending = TPAUtil.getRequest(player);
        if (pending == null) {
            LinkUtil.send(sender, "commands.tpaaccept.fail.no-request");
            return true;
        }

        if (args.length == 1) {
            final Player expected = Bukkit.getPlayer(args[0]);
            if (expected == null || !expected.getUniqueId().equals(pending.sender())) {
                LinkUtil.send(sender, "commands.tpaaccept.fail.no-request-from", "player", args[0]);
                return true;
            }
        }

        final Player requester = Bukkit.getPlayer(pending.sender());
        TPAUtil.accept(player);

        if (requester == null) {
            LinkUtil.send(sender, "commands.tpaaccept.fail.player-offline");
            return true;
        }

        requester.teleport(player.getLocation());
        LinkUtil.send(sender, "commands.tpaaccept.success.self", "player", requester.getName());
        LinkUtil.send(requester, "commands.tpaaccept.success.other", "player", player.getName());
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