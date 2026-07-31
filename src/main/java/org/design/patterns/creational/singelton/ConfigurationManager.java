package org.design.patterns.creational.singelton;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager {

    private static ConfigurationManager instance;

    private final Map<String, String> configurations;

    private ConfigurationManager() {
        configurations = new HashMap<>();
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }

        return instance;
    }

    public String get(String key) {
        return configurations.get(key);
    }

    public void put(String key, String value) {
        configurations.put(key, value);
    }
}
