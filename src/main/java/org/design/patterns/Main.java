package org.design.patterns;

import org.design.patterns.creational.singelton.ConfigurationManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        config1.put("database.url", "localhost:5432");

        System.out.println(config2.get("database.url"));

        System.out.println(config1 == config2);
    }
}