package com.activemesa.creational.singelton.practical.fullsolid.exercise1;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class ConfigManager {
    private static ConfigManager _instance;
    private final HashMap<String, String> configSettings;

    private ConfigManager() {
        configSettings = new HashMap<>();
    }

    /**
     * Public method to get the single instance of ConfigManager.
     * @return The single instance of ConfigManager.
     */
    public static synchronized ConfigManager getInstance() {
        if (_instance == null) {
            _instance = new ConfigManager();
        }
        return _instance;
    }

    public void loadConfig(String configFilePath) {
        File conigFile = new File(configFilePath);
        try {
            Scanner scanner = new Scanner(conigFile);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] keyValue = line.split(",", 2);
                if (keyValue.length == 2) {
                    // Trim the key and value to remove any leading/trailing whitespace and save in HashMap
                    String key = keyValue[0].trim();
                    String value = keyValue[1].trim();
                    configSettings.put(key, value);
                }
            }
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getSetting(String key) {
        // Return the value associated with the key or "Not Found"
        return configSettings.getOrDefault(key, "Not Found");
    }

    /**
     * Generates a simple CSV configuration file for testing purposes.
     * @param filename The name of the file to create.
     */
    public static void createTestConfigFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("database.host,localhost");
            writer.println("database.port,5432");
            writer.println("database.user,admin");
            writer.println("database.password,password");
            writer.println("api.host,0.0.0.0");
            writer.println("api.port,8000");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Main method for simple testing of the ConfigManager functionality.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Generate a test configuration file.
        String testFilename = "D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Csv/testConfig.csv";
        createTestConfigFile(testFilename);

         ConfigManager configManager = ConfigManager.getInstance();
         configManager.loadConfig(testFilename);

         // Simple tests to demonstrate functionality.
         System.out.println("Testing ConfigManager:");
         String[] testKeys = {"database.host", "api.port", "nonexistent.key"};
         for (String key : testKeys) {
             System.out.printf("%s: %s%n", key, configManager.getSetting(key));
         }
    }
}
