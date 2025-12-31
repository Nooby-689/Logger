package logger.dumply.FileManagers;
import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigClass {
    private static File file;
    private static FileConfiguration dmpfile;

    public static void setup() {
        file = new File(Bukkit.getServer().getPluginManager().getPlugin("dmp").getDataFolder(), "dmpConfig.yml");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Coudnt setup the file");
            }
            
        }
        dmpfile = YamlConfiguration.loadConfiguration(file);
    }

    public static FileConfiguration get() {
        return dmpfile;
    }

    public static void save() {
        try {
            dmpfile.save(file);
        } catch (IOException e) {
            System.out.println("Coudnt save the file");
        }
    }

    public static void reload() {
        dmpfile = YamlConfiguration.loadConfiguration(file);
    }

}
