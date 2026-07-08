package me.abdelaziz.tasks.utils.command;

import me.abdelaziz.tasks.utils.util.config.LinkUtil;
import me.abdelaziz.tasks.utils.util.config.message.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TrashCommand implements CommandExecutor {

    private static final int TRASH_SIZE = 54;

    @Override
    public boolean onCommand(
            @NotNull final CommandSender sender,
            @NotNull final Command command,
            @NotNull final String label,
            @NotNull final String @NotNull [] args
    ) {
        if (!(sender instanceof Player player)) {
            LinkUtil.send(sender, "commands.trash.fail.player-only");
            return true;
        }

        player.openInventory(Bukkit.createInventory(null, TRASH_SIZE, MessageUtil.getMINI().deserialize("<red>Trash")));
        return true;
    }
}