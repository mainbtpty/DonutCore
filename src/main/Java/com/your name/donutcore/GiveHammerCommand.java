package com.yourname.donutcore;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import net.md_5.bungee.api.ChatColor;
import java.util.Arrays;

public class GiveHammerCommand implements CommandExecutor {

    private final DonutCore plugin;

    public GiveHammerCommand(DonutCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command!");
            return true;
        }

        Player player = (Player) sender;
        ItemStack hammer = new ItemStack(Material.DIAMOND_PICKAXE);
        ItemMeta meta = hammer.getItemMeta();

        if (meta != null) {
            meta.setDisplayName(ChatColor.GOLD + "" + ChatColor.BOLD + "Trench Hammer");
            meta.setLore(Arrays.asList(
                ChatColor.GRAY + "A powerful premium tool.",
                ChatColor.RED + "Breaks blocks in a 3x3 area!"
            ));

            // Secure PDC Tagging
            NamespacedKey key = new NamespacedKey(plugin, "custom_tool_type");
            meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, "TRENCH_HAMMER");
            hammer.setItemMeta(meta);
        }

        player.getInventory().addItem(hammer);
        player.sendMessage(ChatColor.GREEN + "You have been given the premium Trench Hammer!");
        return true;
    }
}
