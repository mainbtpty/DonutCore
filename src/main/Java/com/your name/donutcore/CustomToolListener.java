package com.yourname.donutcore;

import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class CustomToolListener implements Listener {

    private final DonutCore plugin;
    private final NamespacedKey toolKey;

    public CustomToolListener(DonutCore plugin) {
        this.plugin = plugin;
        this.toolKey = new NamespacedKey(plugin, "custom_tool_type");
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item.getType().isAir() || !item.hasItemMeta()) return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;
        
        if (!meta.getPersistentDataContainer().has(toolKey, PersistentDataType.STRING)) return;

        String toolType = meta.getPersistentDataContainer().get(toolKey, PersistentDataType.STRING);

        if ("TRENCH_HAMMER".equals(toolType)) {
            execute3x3Break(event.getBlock(), player);
        }
    }

    private void execute3x3Break(Block centerBlock, Player player) {
        BlockFace face = player.getTargetBlockFace(5);
        if (face == null) return;

        int xs = (face.getModX() == 0) ? 1 : 0;
        int ys = (face.getModY() == 0) ? 1 : 0;
        int zs = (face.getModZ() == 0) ? 1 : 0;

        ItemStack tool = player.getInventory().getItemInMainHand();

        for (int x = -xs; x <= xs; x++) {
            for (int y = -ys; y <= ys; y++) {
                for (int z = -zs; z <= zs; z++) {
                    if (x == 0 && y == 0 && z == 0) continue;

                    Block relative = centerBlock.getRelative(x, y, z);
                    
                    if (relative.getType().isAir() || relative.getType().getHardness() < 0) continue;

                    relative.breakNaturally(tool);
                }
            }
        }
    }
}
