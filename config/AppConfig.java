<<<<<<< HEAD
package edu.ccrm.config;
=======
package config;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class AppConfig {
    private static AppConfig instance;
    private final Properties properties;
    
    private AppConfig() {
        properties = new Properties();
        loadDefaultProperties();
    }
    
    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    
    private void loadDefaultProperties() {
        properties.setProperty("data.directory", "data");
        properties.setProperty("backup.directory", "backups");
        properties.setProperty("max.credits.per.semester", "18");
    }
    
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public Path getDataDirectory() {
        return Paths.get(properties.getProperty("data.directory"));
    }
    
    public Path getBackupDirectory() {
        return Paths.get(properties.getProperty("backup.directory"));
    }
    
    public int getMaxCreditsPerSemester() {
        return Integer.parseInt(properties.getProperty("max.credits.per.semester"));
    }
    
    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }
}