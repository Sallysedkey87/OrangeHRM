package org.example.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private final Properties props = new Properties();

    public TestConfig() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("testdata.properties")) {
            if (is != null) {
                props.load(is);
            }
        } catch (IOException e) {
            // ignore; defaults below
        }
    }

    private String get(String key, String def) {
        return System.getProperty(key, props.getProperty(key, def));
    }

    public String baseUrl() {
        return get("baseUrl", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public String username() {
        return get("username", "Admin");
    }

    public String password() {
        return get("password", "admin123");
    }
}
