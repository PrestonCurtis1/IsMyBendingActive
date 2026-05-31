package me.unprankable.IsMyBendingActive;

import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BossBarManager {
    private BossBar bossBar;
    private Player bossBarPlayer;
    private static String titlePrefix;
    private boolean visible;
    private BukkitTask task;
    private static ConcurrentHashMap<UUID, BossBarManager> playerBossBars = new ConcurrentHashMap<>();

    BossBarManager(Player player){
        titlePrefix = ConfigManager.defaultConfig.get().getString(IsMyBendingActive.path + "bossBarPrefix", "Bending: ");
        String bendingStatus = IsMyBendingActive.bendingActive(player);
        String title = titlePrefix + bendingStatus;
        BarColor color;
        if (bendingStatus.equals("Active")){
            color = BarColor.GREEN;
        } else {
            color = BarColor.RED;
        }
        BarStyle style = BarStyle.SOLID;
        bossBar = Bukkit.createBossBar(title, color, style);
        bossBar.setProgress(1);
        bossBarPlayer = player;
        playerBossBars.put(player.getUniqueId(), this);
        showBossBar();

    }

    public static BossBarManager getBossBar(Player player){
        return playerBossBars.get(player.getUniqueId());
    }

    public void showBossBar(){
        if (bossBar != null && !visible){
            bossBar.addPlayer(bossBarPlayer);
            visible = true;
            long updateIntervalTicks = ConfigManager.defaultConfig.get().getLong(IsMyBendingActive.path + "updateIntervalTicks", 100L);
            task = Bukkit.getScheduler().runTaskTimer(IsMyBendingActive.plugin, () -> {
                updateBossBar();
            }, 0L, updateIntervalTicks);
        }

    }

    public void removeBossBar(){
        if (bossBar != null && visible){
            bossBar.removePlayer(bossBarPlayer);
            visible = false;
            task.cancel();
        }
    }

    public void updateBossBar(){
        if (bossBar != null){
            String bendingStatus = IsMyBendingActive.bendingActive(bossBarPlayer);
            bossBar.setTitle(titlePrefix + bendingStatus);
            if (bendingStatus.equals("Active")){
                bossBar.setColor(BarColor.GREEN);
            } else {
                bossBar.setColor(BarColor.RED);
            }
        }
    }

    public void toggleBossBar() {
        if (visible) {
            removeBossBar();
        } else {
            showBossBar();
        }
    }

    public boolean isToggledOn() {
        return visible;
    }
}
