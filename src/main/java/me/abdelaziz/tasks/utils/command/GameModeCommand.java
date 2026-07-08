package me.abdelaziz.tasks.utils.command;

import me.abdelaziz.tasks.utils.util.command.TabUtil;
import me.abdelaziz.tasks.utils.util.config.LinkUtil;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class GameModeCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NonNull final String @NonNull[] args
    ) {
        if (args.length == 0) {
            LinkUtil.send(sender, "commands.gamemode.fail.incomplete-args");
            return true;
        }

        final GameMode mode = toGameMode(args[0]);
        if (mode == null) {
            LinkUtil.send(sender, "commands.gamemode.fail.invalid-gamemode", "gamemode", args[0]);
            return true;
        }

        final Player target = resolveTarget(sender, args);
        if (target == null) {
            if (args.length == 1) {
                LinkUtil.send(sender, "commands.gamemode.fail.player-only");
                return true;
            }

            LinkUtil.send(sender, "commands.gamemode.fail.invalid-player", "gamemode", args[0], "player", args[1]);
            return true;
        }

        target.setGameMode(mode);

        if (target.getUniqueId().equals(senderUniqueId(sender))) {
            LinkUtil.send(target, "commands.gamemode.success.self", "gamemode", toTitleCase(mode.name()));
            return true;
        }

        LinkUtil.send(sender, "commands.gamemode.success.other", "gamemode", toTitleCase(mode.name()), "player", target.getName());
        return true;
    }

    @Override
    public @NonNull List<String> onTabComplete(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        return switch (args.length) {
            case 1 -> TabUtil.getSuggestion(args[0], Arrays.stream(GameMode.values()).map(mode -> mode.name().toLowerCase(Locale.ROOT)).toList());
            case 2 -> TabUtil.getSuggestion(args[1], Bukkit.getOnlinePlayers().stream().map(Player::getName).toList());
            default -> List.of();
        };
    }

    private static Player resolveTarget(final CommandSender sender, final String[] args) {
        if (args.length == 1)
            return sender instanceof Player player ? player : null;

        return Bukkit.getPlayer(args[1]);
    }

    private static UUID senderUniqueId(final CommandSender sender) {
        return sender instanceof Player player ? player.getUniqueId() : null;
    }

    private static GameMode toGameMode(String arg) {
        if (arg == null)
            return null;

        arg = arg.toLowerCase(Locale.ROOT).trim();

        return switch (arg) {
            case "0", "s", "survival" -> GameMode.SURVIVAL;
            case "1", "c", "creative" -> GameMode.CREATIVE;
            case "2", "a", "adventure" -> GameMode.ADVENTURE;
            case "3", "sp", "spectator" -> GameMode.SPECTATOR;
            default -> null;
        };
    }

    private static String toTitleCase(final String text) {
        return Character.toUpperCase(text.charAt(0)) + text.substring(1).toLowerCase(Locale.ROOT);
    }
}