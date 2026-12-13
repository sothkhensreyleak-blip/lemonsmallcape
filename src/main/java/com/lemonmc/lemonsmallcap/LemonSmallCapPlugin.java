package com.lemonmc.lemonsmallcap;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LemonSmallCapPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        for (Player player : Bukkit.getOnlinePlayers()) {
            applyTabName(player);
        }
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new NameExpansion().register();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        applyTabName(event.getPlayer());
    }

    private void applyTabName(Player player) {
        String converted = SmallCapsUtil.toSmallCaps(player.getName());
        player.playerListName(Component.text(converted));
    }

    private final class NameExpansion extends PlaceholderExpansion {

        @Override
        public @NotNull String getIdentifier() {
            return "lemonsmallcap";
        }

        @Override
        public @NotNull String getAuthor() {
            return "LemonMC";
        }

        @Override
        public @NotNull String getVersion() {
            return getPluginMeta().getVersion();
        }

        @Override
        public boolean persist() {
            return true;
        }

        @Override
        public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {
            if (player == null || player.getName() == null) {
                return "";
            }
            if (params.equalsIgnoreCase("name")) {
                return SmallCapsUtil.toSmallCaps(player.getName());
            }
            return null;
        }
    }
}
