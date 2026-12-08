
package com.davin.antilag;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;

public class DavinAntiLag extends JavaPlugin implements Listener {

    private static final String TITLE = "§8VINFX Dashboard";

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);

        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getOpenInventory().getTitle().equals(TITLE)) {
                    updateGUI(player.getOpenInventory().getTopInventory());
                }
            }
        }, 40L, 40L);

        getLogger().info("DAVIN-ANTILAG VINFX enabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender,
            Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("vinfx")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("Players only!");
                return true;
            }

            openGUI((Player) sender);
            return true;
        }

        if (command.getName().equalsIgnoreCase("davinlag")) {
            sender.sendMessage("§aDAVIN-ANTILAG §7Version 1.0.0");
            sender.sendMessage("§eUse /vinfx to open VINFX Dashboard");
            return true;
        }

        return true;
    }

    private void openGUI(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27, TITLE);
        updateGUI(gui);
        player.openInventory(gui);
    }

    private void updateGUI(Inventory gui) {
        gui.clear();

        Runtime runtime = Runtime.getRuntime();

        long used = (runtime.totalMemory() - runtime.freeMemory())
                / 1024 / 1024;

        long max = runtime.maxMemory() / 1024 / 1024;

        double tps = Bukkit.getTPS()[0];
        double mspt = Bukkit.getAverageTickTime();

        gui.setItem(10, item(Material.CLOCK,
                "§aTPS Monitor",
                "§7TPS: §f" + String.format("%.2f", tps),
                "§7Target: §a20.00"));

        gui.setItem(11, item(Material.REDSTONE,
                "§eMSPT Monitor",
                "§7MSPT: §f" + String.format("%.2f", mspt),
                "§7Target: §aBelow 50 ms"));

        gui.setItem(12, item(Material.GREEN_DYE,
                "§aRAM Monitor",
                "§7Used: §f" + used + " MB",
                "§7Maximum: §f" + max + " MB"));

        gui.setItem(13, item(Material.EMERALD,
                "§bVINFX",
                "§7DAVIN-ANTILAG",
                "§7Server Performance Dashboard"));

        gui.setItem(14, item(Material.PLAYER_HEAD,
                "§bOnline Players",
                "§7Players: §f" + Bukkit.getOnlinePlayers().size()));

        gui.setItem(15, item(Material.GRASS_BLOCK,
                "§aWorld Information",
                "§7Worlds: §f" + Bukkit.getWorlds().size()));

        gui.setItem(16, item(Material.COMPASS,
                "§eRefresh",
                "§7Auto refresh: §aEnabled",
                "§7Updates every 2 seconds"));
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().getTitle().equals(TITLE)) {
            event.setCancelled(true);
        }
    }

    private ItemStack item(Material material,
            String name, String... lore) {

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(java.util.Arrays.asList(lore));
            item.setItemMeta(meta);
        }

        return item;
    }
                             }

