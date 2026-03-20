package com.qwertydev.quickalias;

import java.util.HashMap;
import java.util.Map;

public class AliasManager {
    private final Map<String, String> aliases = new HashMap<>();
    
    public void loadAliases(Map<String, String> loadedAliases) {
        this.aliases.clear();
        this.aliases.putAll(loadedAliases);
    }
    
    public void addAlias(String alias, String command) {
        this.aliases.put(alias.toLowerCase(), command);
    }
    
    public void removeAlias(String alias) {
        this.aliases.remove(alias.toLowerCase());
    }
    
    public String getCommand(String alias) {
        return this.aliases.get(alias.toLowerCase());
    }
    
    public Map<String, String> getAllAliases() {
        return new HashMap<>(this.aliases);
    }
    
    public boolean isAlias(String alias) {
        return this.aliases.containsKey(alias.toLowerCase());
    }
}