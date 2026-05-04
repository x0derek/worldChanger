package x0derek.worldChanger.subcommands;
import org.bukkit.WorldCreator;
import x0derek.worldChanger.SubCommand;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class DeleteSubCommand implements SubCommand {
    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /delete <world>");
            return;
        }
        World world = Bukkit.getWorld(args[0]);
        if (world == null){
            player.sendMessage(ChatColor.RED + "World " + args[0] + " not found!");
            return;
        }
        if (args[0].equals("world") || args[0].equals("world_nether") || args[0].equals("world_the_end")) {
            player.sendMessage(ChatColor.RED + "Cannot delete default world!");
            return;
        }
        World defaultWorld = Bukkit.getWorld("world");
        world.getPlayers().forEach(p -> p.teleport(defaultWorld.getSpawnLocation()));
        World nether = Bukkit.getWorld(args[0] + "_nether");
        if (nether != null) {
            nether.getPlayers().forEach(p -> p.teleport(defaultWorld.getSpawnLocation()));
        }
        World the_end = Bukkit.getWorld(args[0] + "_the_end");
        if (the_end != null) {
            the_end.getPlayers().forEach(p -> p.teleport(defaultWorld.getSpawnLocation()));
        }
        Bukkit.unloadWorld(world, false);
        Bukkit.unloadWorld(args[0] + "_nether", false);
        Bukkit.unloadWorld(args[0] + "_the_end", false);
        player.sendMessage(ChatColor.GREEN + "Deleted world " + args[0]);
        return;
    }
}
