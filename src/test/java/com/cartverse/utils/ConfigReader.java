package com.cartverse.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
//🧠 What is happening here?
//Reads file once (static block)
//Stores values in memory
//Provides method to fetch values
//🎯 Interview Answer
//
//I used a utility class with a static block to load configuration properties once and reuse them across
// the framework.
