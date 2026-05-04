package x0derek.worldChanger.subcommands;
import x0derek.worldChanger.SubCommand;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.Player;

public class CreateSubCommand implements SubCommand {
    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /create <world>");
            return;
        }
        World world = Bukkit.getWorld(args[0]);
        if (world != null){
            player.sendMessage(ChatColor.RED + "World Name: " + world.getName() + "already exists!");
            return;
        }
        world = new WorldCreator(args[0]).createWorld();
        if (world == null) {
            player.sendMessage(ChatColor.RED + "Failed to create world!");
            return;
        }
        new WorldCreator(args[0] + "_nether")
                .environment(World.Environment.NETHER)
                .createWorld();
        new WorldCreator(args[0] + "_the_end")
                .environment(World.Environment.THE_END)
                .createWorld();
        player.teleport(world.getSpawnLocation());
        player.sendMessage(ChatColor.GREEN + "Teleported to world " + world.getName());
        return;
    }
}
