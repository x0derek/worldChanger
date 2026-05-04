package x0derek.worldChanger.subcommands;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import x0derek.worldChanger.SubCommand;

import java.util.concurrent.atomic.AtomicInteger;

public class ListSubCommand implements SubCommand {
    @Override
    public void execute(Player player, String[] args) {
        player.sendMessage(ChatColor.GOLD + "" + ChatColor.BOLD + "=== World List ===");
        AtomicInteger i = new AtomicInteger(1);
        Bukkit.getWorlds().forEach(world -> {
            player.sendMessage(ChatColor.YELLOW + "" + i.getAndIncrement() + ChatColor.GREEN + ". " + world.getName());
        });
        player.sendMessage(ChatColor.GOLD + "" + ChatColor.BOLD + "===========================");
    }
}
