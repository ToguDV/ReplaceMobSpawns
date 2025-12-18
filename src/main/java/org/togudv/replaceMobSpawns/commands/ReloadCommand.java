package org.togudv.replaceMobSpawns.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.togudv.replaceMobSpawns.ReplaceMobSpawns;

public class ReloadCommand implements CommandExecutor {

    private final ReplaceMobSpawns plugin;

    public ReloadCommand(ReplaceMobSpawns plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        // permission check: only console or players with permission
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (!p.hasPermission("replacemobspawns.reload")) {
                p.sendMessage("§cNo tienes permiso para usar este comando.");
                return true;
            }
        }

        // perform reload
        plugin.reloadPlugin();

        String msg = "§aReplaceMobSpawns: configuración recargada.";
        sender.sendMessage(msg);
        if (!(sender instanceof ConsoleCommandSender)) {
            plugin.getLogger().info("Configuration reloaded by " + sender.getName());
        }
        return true;
    }
}

