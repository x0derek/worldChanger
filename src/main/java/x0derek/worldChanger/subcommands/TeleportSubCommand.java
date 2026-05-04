package x0derek.worldChanger.subcommands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Player;
import x0derek.worldChanger.SubCommand;

public class TeleportSubCommand implements SubCommand {
    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0){
            player.sendMessage(ChatColor.RED + "Usage: /world <world>");
            return;
        }
        World world = Bukkit.getWorld(args[0]);
        if (world == null){
            player.sendMessage(ChatColor.RED + "World " + args[0] + " not found!");
            return;
        }
        player.teleport(world.getSpawnLocation());
        player.sendMessage(ChatColor.GREEN + "Teleported to world " + world.getName());
        return;
    }
}
