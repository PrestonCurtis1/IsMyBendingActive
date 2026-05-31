package me.unprankable.IsMyBendingActive;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BossBarToggleCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command!");
            return true;
        }
        
        Player player = (Player) sender;
        BossBarManager manager = BossBarManager.getBossBar(player);
        
        if (manager != null) {
            manager.toggleBossBar();
            if (manager.isToggledOn()) {
                player.sendMessage("§aYour bossbar is now §2ON");
            } else {
                player.sendMessage("§cYour bossbar is now §4OFF");
            }
        } else {
            player.sendMessage("§cError: Bossbar manager not found!");
        }
        return true;
    }
}

