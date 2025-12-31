package logger.dumply;

import org.bukkit.plugin.java.JavaPlugin;
import logger.dumply.managers.PluginManager;
import logger.dumply.listeners.PlayerListener;

public class Logger extends JavaPlugin {
    
    @Override
    public void onEnable() {
    
        PluginManager.getInstance().initialize();
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        
        getLogger().info("Logger has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Logger has been disabled!");
    }
    
}