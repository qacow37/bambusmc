package io.qacow37.bambusmc;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.Material;

public final class CactusListener implements Listener {
    private final Plugin plugin;
    private final Config.Cactus config;

    public CactusListener(Plugin plugin, Config.Cactus config) {
        this.plugin = plugin;
        this.config = config;
    }

    @EventHandler
    public void onDestroyItem(EntityDamageByBlockEvent event) {
        if (this.config.preventDestroyingItems) {
            Block block = event.getDamager();
            Entity entity = event.getEntity();
            if (entity instanceof Item) {
                if (block.getType() == Material.CACTUS) {
                    event.setCancelled(
                        true
                    );
                }
            }
        }
    }
}
