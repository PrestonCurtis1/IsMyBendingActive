package me.unprankable.IsMyBendingActive;

import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.region.RegionProtection;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class IsMyBendingActive extends JavaPlugin {
    public static IsMyBendingActive plugin;
    public static String path = "unprankable.ismybendingactive.";
    @Override
    public void onEnable() {
        plugin = this;
        getServer().getPluginManager().registerEvents(new PluginListener(), this);
        getCommand("bendbar").setExecutor(new BossBarToggleCommand());
        ConfigManager.defaultConfig.get().addDefault(path + "updateIntervalTicks", 100);
        ConfigManager.defaultConfig.get().addDefault(path + "bossBarPrefix", "Bending: ");
        ConfigManager.defaultConfig.save();
        
        // Register PlaceholderAPI expansion if available
        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new BendingPlaceholder().register();
        }
        // Plugin startup logic
    }
    
    public static boolean isBendingToggled(Player player){
        BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer != null){
            return bPlayer.isToggled();
        }
        return true;
    }

    public static boolean isRegionProtected(Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null){
            return false;
        }
        final CoreAbility boundAbility = bPlayer.getBoundAbility();
        if (boundAbility == null){
            return false;
        }
        return RegionProtection.isRegionProtected(player, player.getLocation(), boundAbility);
    }

    public static String bendingActive(Player player){
        boolean active = !isRegionProtected(player) && isBendingToggled(player);
        if (active){
            return "Active";
        } else {
            return "Inactive";
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
