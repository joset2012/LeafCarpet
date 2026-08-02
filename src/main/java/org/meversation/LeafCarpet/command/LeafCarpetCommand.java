package org.meversation.LeafCarpet.command;

import org.meversation.LeafCarpet.LeavesPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

/**
 * /leafcarpet 命令的实现
 */
public class LeafCarpetCommand implements CommandExecutor {

    private final LeavesPlugin plugin;

    public LeafCarpetCommand(LeavesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        sender.sendMessage(plugin.getGreetingService().buildGreeting(sender.getName()));
        return true;
    }
}
