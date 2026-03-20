package com.qwertydev.quickalias;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class QuickAlias extends JavaPlugin {
    private ConfigManager configManager;
    private AliasManager aliasManager;
    
    @Override
    public void onEnable() {
        this.configManager = new ConfigManager(this);
        this.aliasManager = new AliasManager();
        
        configManager.loadConfig();
        aliasManager.loadAliases(configManager.getAliases());
        
        getCommand("alias").setExecutor(new AliasCommand(this));
        getServer().getPluginManager().registerEvents(new AliasListener(this), this);
        
        getLogger().info("QuickAlias enabled with " + aliasManager.getAllAliases().size() + " aliases");
    }
    
    @Override
    public void onDisable() {
        configManager.saveAliases(aliasManager.getAllAliases());
        getLogger().info("QuickAlias disabled");
    }
}