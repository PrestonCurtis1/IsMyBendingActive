package me.unprankable.IsMyBendingActive;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class BendingPlaceholder extends PlaceholderExpansion {
    @Override
    public @NotNull String getIdentifier() {
        return "bending";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Unprankable";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (params.equalsIgnoreCase("active")) {
            return IsMyBendingActive.bendingActive(player);
        }
        return null;
    }
}


