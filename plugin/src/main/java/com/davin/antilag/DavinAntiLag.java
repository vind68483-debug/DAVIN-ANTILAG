
package com.davin.antilag;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;

public class DavinAntiLag extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("DAVIN-ANTILAG enabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender,
            Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("vinfx")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("Players only!");
                return true;
            }

            Player player = (Player) sender;
            openGUI(player);
            return true;
        }
        return true;
    }

    private void openGUI(Player player) {
        Inventory gui = Bukkit.createInventory(
                null, 27, "§8VINFX Dashboard");

        gui.setItem(11, item(Material.CLOCK,
                "§aTPS Monitor",
                "§7TPS: " +
                String.format("%.2f", Bukkit.getTPS()[0])));

        gui.setItem(13, item(Material.EMERALD,
                "§aDAVIN ANTI-LAG",
                "§7Auto Optimization"));

        gui.setItem(15, item(Material.REDSTONE,
                "§eMSPT Monitor",
                "§7MSPT: " +
                String.format("%.2f",
                Bukkit.getAverageTickTime())));

        player.openInventory(gui);
    }

    private ItemStack item(Material material,
            String name, String lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(name);
        meta.setLore(Collections.singletonList(lore));
        item.setItemMeta(meta);

        return item;
    }
          }
