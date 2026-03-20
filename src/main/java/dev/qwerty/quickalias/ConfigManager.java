package com.qwertydev.quickalias;

import org.bukkit.configuration.file.FileConfiguration;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    private final QuickAlias plugin;
    private FileConfiguration config;
    
    public ConfigManager(QuickAlias plugin) {
        this.plugin = plugin;
    }
    
    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }
    
    public Map<String, String> getAliases() {
        Map<String, String> aliases = new HashMap<>();
        if (config.contains("aliases")) {
            for (String alias : config.getConfigurationSection("aliases").getKeys(false)) {
                String command = config.getString("aliases." + alias);
                if (command != null && !command.isEmpty()) {
                    aliases.put(alias.toLowerCase(), command);
                }
            }
        }
        return aliases;
    }
    
    public void saveAliases(Map<String, String> aliases) {
        config.set("aliases", null);
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            config.set("aliases." + entry.getKey(), entry.getValue());
        }
        plugin.saveConfig();
    }
    
    public void reload() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }
}