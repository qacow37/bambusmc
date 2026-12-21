package io.qacow37.bambusmc;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.util.Vector;
import org.bukkit.World;
import org.bukkit.World.Environment;;

public final class EndListener implements Listener {
    private final Plugin plugin;
    private final Config.End config;

    public EndListener(Plugin plugin, Config.End config) {
        this.plugin = plugin;
        this.config = config;
    }

    @EventHandler
    public void onEnterEnd(PlayerChangedWorldEvent event) {
        if (this.config.endPortalPreventsFallDamage) {
            Player player = event.getPlayer();
            World world = player.getWorld();
            Environment env = world.getEnvironment();
            if (env == Environment.THE_END) {
                player.setFallDistance(
                    0.0f
                );
            }
        }
    }
}
