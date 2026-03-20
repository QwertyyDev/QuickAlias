package com.qwertydev.quickalias;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.server.TabCompleteEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AliasListener implements Listener {
    private final QuickAlias plugin;
    private CommandMap commandMap;
    
    public AliasListener(QuickAlias plugin) {
        this.plugin = plugin;
        try {
            Field field = Bukkit.getServer().getClass().getDeclaredField("commandMap");
            field.setAccessible(true);
            this.commandMap = (CommandMap) field.get(Bukkit.getServer());
        } catch (Exception e) {
            plugin.getLogger().warning("Could not access command map for tab completion");
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCommandPreprocess(PlayerCommandPreprocessEvent event) {
        String message = event.getMessage();
        if (!message.startsWith("/")) {
            return;
        }
        
        String[] parts = message.substring(1).split(" ", 2);
        String commandLabel = parts[0].toLowerCase();
        
        if (plugin.getAliasManager().isAlias(commandLabel)) {
            String targetCommand = plugin.getAliasManager().getCommand(commandLabel);
            String newMessage = "/" + targetCommand;
            
            if (parts.length > 1) {
                newMessage += " " + parts[1];
            }
            
            event.setMessage(newMessage);
        }
    }
    
    @EventHandler
    public void onTabComplete(TabCompleteEvent event) {
        String buffer = event.getBuffer();
        
        if (!buffer.startsWith("/")) {
            return;
        }
        
        String[] parts = buffer.substring(1).split(" ", 2);
        String commandLabel = parts[0].toLowerCase();
        
        if (plugin.getAliasManager().isAlias(commandLabel)) {
            String targetCommand = plugin.getAliasManager().getCommand(commandLabel);
            String[] targetParts = targetCommand.split(" ");
            String baseCommand = targetParts[0];
            
            if (commandMap != null) {
                Command cmd = commandMap.getCommand(baseCommand);
                if (cmd != null) {
                    try {
                        List<String> argsList = new ArrayList<>();
                        for (int i = 1; i < targetParts.length; i++) {
                            argsList.add(targetParts[i]);
                        }
                        if (parts.length > 1 && !parts[1].isEmpty()) {
                            argsList.addAll(Arrays.asList(parts[1].split(" ")));
                        }
                        
                        String[] args = argsList.toArray(new String[0]);
                        List<String> completions = cmd.tabComplete(event.getSender(), baseCommand, args);
                        
                        if (completions != null && !completions.isEmpty()) {
                            event.setCompletions(completions);
                        }
                    } catch (Exception e) {
                    }
                }
            }
        }
    }
}