package x0derek.worldChanger;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x0derek.worldChanger.subcommands.CreateSubCommand;
import x0derek.worldChanger.subcommands.DeleteSubCommand;
import x0derek.worldChanger.subcommands.ListSubCommand;
import x0derek.worldChanger.subcommands.TeleportSubCommand;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WorldCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)){
            sender.sendMessage(ChatColor.RED + "Only players can execute this command!");
            return true;
        }
        if (args.length == 0){
            sender.sendMessage(ChatColor.RED + "Usage: /world <subcommand> <name>");
            return true;
        }
        switch (args[0]) {
            case "create":
                new CreateSubCommand().execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "list":
                new ListSubCommand().execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "tp":
                new TeleportSubCommand().execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            case "delete":
                new DeleteSubCommand().execute(player, Arrays.copyOfRange(args, 1, args.length));
                break;
            default:
                player.sendMessage(ChatColor.RED + "Unknown subcommand! Usage: /world <create|tp|list> <name>");
                break;
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            return List.of("create", "tp", "delete", "list");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("tp")) {
            return Bukkit.getWorlds().stream()
                    .map(World::getName)
                    .collect(Collectors.toList());
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("delete")) {
            return Bukkit.getWorlds().stream()
                    .map(World::getName)
                    .collect(Collectors.toList());
        }
        return List.of();
    }
}
