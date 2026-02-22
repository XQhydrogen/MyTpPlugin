package com.xq.plugin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class MyTpPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MyTpPlugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("MyTpPlugin disabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command!");
            return true;
        }

        Player player = (Player) sender;

        // Check if OP
        if (!player.isOp()) {
            player.sendMessage("You don't have permission!");
            return true;
        }

        if (command.getName().equalsIgnoreCase("tpworld")) {
            if (args.length < 1) {
                player.sendMessage("Usage: /tpworld <world name>");
                return false;
            }

            String worldName = args[0];
            World targetWorld = Bukkit.getWorld(worldName);

            if (targetWorld == null) {
                player.sendMessage("World " + worldName + " does not exist!");
                return true;
            }

            player.teleport(targetWorld.getSpawnLocation());
            player.sendMessage("Teleported to world " + worldName);
            return true;
        }

        if (command.getName().equalsIgnoreCase("overworld")) {
            World overworld = Bukkit.getWorlds().get(0);
            player.teleport(overworld.getSpawnLocation());
            player.sendMessage("Teleported to Overworld");
            return true;
        }

        if (command.getName().equalsIgnoreCase("nether")) {
            World nether = Bukkit.getWorld("world_nether");
            if (nether == null) {
                player.sendMessage("Nether world does not exist!");
                return true;
            }
            player.teleport(nether.getSpawnLocation());
            player.sendMessage("Teleported to Nether");
            return true;
        }

        if (command.getName().equalsIgnoreCase("end")) {
            World end = Bukkit.getWorld("world_the_end");
            if (end == null) {
                player.sendMessage("End world does not exist!");
                return true;
            }
            player.teleport(end.getSpawnLocation());
            player.sendMessage("Teleported to End");
            return true;
        }

        return false;
    }
}