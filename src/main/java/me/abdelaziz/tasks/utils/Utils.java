package me.abdelaziz.tasks.utils;

import me.abdelaziz.tasks.utils.command.*;
import me.abdelaziz.tasks.utils.command.tpa.TPAAcceptCommand;
import me.abdelaziz.tasks.utils.command.tpa.TPACommand;
import me.abdelaziz.tasks.utils.command.tpa.TPADenyCommand;
import me.abdelaziz.tasks.utils.listener.MainListener;
import me.abdelaziz.tasks.utils.util.config.message.MessageUtil;
import me.abdelaziz.tasks.utils.util.config.sound.SoundUtil;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class Utils extends JavaPlugin {

    private static boolean papi;
    private static Utils instance;

    @Override
    public void onEnable() {
        instance = this;

        SoundUtil.load();
        MessageUtil.load();

        getServer().getPluginManager().registerEvents(new MainListener(), this);

        papi = getServer().getPluginManager().isPluginEnabled("PlaceholderAPI");

        Objects.requireNonNull(getCommand("Fix")).setExecutor(new FixCommand());
        Objects.requireNonNull(getCommand("God")).setExecutor(new GodCommand());
        Objects.requireNonNull(getCommand("Trash")).setExecutor(new TrashCommand());

        Objects.requireNonNull(getCommand("TPA")).setExecutor(new TPACommand());
        Objects.requireNonNull(getCommand("TPADeny")).setExecutor(new TPADenyCommand());
        Objects.requireNonNull(getCommand("TPAAccept")).setExecutor(new TPAAcceptCommand());

        Objects.requireNonNull(getCommand("OpenInv")).setExecutor(new InventoryCommand());
        Objects.requireNonNull(getCommand("GameMode")).setExecutor(new GameModeCommand());
        Objects.requireNonNull(getCommand("EnderChest")).setExecutor(new EnderChestCommand());
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public static Utils getInstance() {
        return instance;
    }

    public static boolean isPapi() {
        return papi;
    }
}
