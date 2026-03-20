package com.qwertydev.quickalias;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class AliasCommand implements CommandExecutor, TabCompleter {
    private final QuickAlias plugin;
    
    public AliasCommand(QuickAlias plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("quickalias.admin")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission to use this command.");
            return true;
        }
        
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }
        
        String subCommand = args[0].toLowerCase();
        
        switch (subCommand) {
            case "add":
                if (args.length < 3) {
                    sender.sendMessage(ChatColor.RED + "Usage: /alias add <alias> <command>");
                    return true;
                }
                String alias = args[1].toLowerCase();
                String targetCommand = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                plugin.getAliasManager().addAlias(alias, targetCommand);
                plugin.getConfigManager().saveAliases(plugin.getAliasManager().getAllAliases());
                sender.sendMessage(ChatColor.GREEN + "Alias '" + alias + "' added for command '" + targetCommand + "'");
                break;
                
            case "remove":
                if (args.length < 2) {
                    sender.sendMessage(ChatColor.RED + "Usage: /alias remove <alias>");
                    return true;
                }
                String removeAlias = args[1].toLowerCase();
                if (!plugin.getAliasManager().isAlias(removeAlias)) {
                    sender.sendMessage(ChatColor.RED + "Alias '" + removeAlias + "' does not exist.");
                    return true;
                }
                plugin.getAliasManager().removeAlias(removeAlias);
                plugin.getConfigManager().saveAliases(plugin.getAliasManager().getAllAliases());
                sender.sendMessage(ChatColor.GREEN + "Alias '" + removeAlias + "' removed.");
                break;
                
            case "list":
                Map<String, String> aliases = plugin.getAliasManager().getAllAliases();
                if (aliases.isEmpty()) {
                    sender.sendMessage(ChatColor.YELLOW + "No aliases configured.");
                    return true;
                }
                sender.sendMessage(ChatColor.GREEN + "=== Configured Aliases ===");
                for (Map.Entry<String, String> entry : aliases.entrySet()) {
                    sender.sendMessage(ChatColor.YELLOW + "/" + entry.getKey() + ChatColor.WHITE + " -> " + ChatColor.AQUA + "/" + entry.getValue());
                }
                break;
                
            case "reload":
                plugin.getConfigManager().reload();
                plugin.getAliasManager().loadAliases(plugin.getConfigManager().getAliases());
                sender.sendMessage(ChatColor.GREEN + "Configuration reloaded. " + plugin.getAliasManager().getAllAliases().size() + " aliases loaded.");
                break;
                
            default:
                sendHelp(sender);
                break;
        }
        
        return true;
    }
    
    private void sendHelp(CommandSender sender) {
        sender.sendMessage(ChatColor.GREEN + "=== QuickAlias Commands ===");
        sender.sendMessage(ChatColor.YELLOW + "/alias add <alias> <command>" + ChatColor.WHITE + " - Add a new alias");
        sender.sendMessage(ChatColor.YELLOW + "/alias remove <alias>" + ChatColor.WHITE + " - Remove an alias");
        sender.sendMessage(ChatColor.YELLOW + "/alias list" + ChatColor.WHITE + " - List all aliases");
        sender.sendMessage(ChatColor.YELLOW + "/alias reload" + ChatColor.WHITE + " - Reload configuration");
    }
    
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        
        if (!sender.hasPermission("quickalias.admin")) {
            return completions;
        }
        
        if (args.length == 1) {
            completions.addAll(Arrays.asList("add", "remove", "list", "reload"));
        } else if (args.length == 2 && args[0].equalsIgnoreCase("remove")) {
            completions.addAll(plugin.getAliasManager().getAllAliases().keySet());
        }
        
        return completions;
    }
}