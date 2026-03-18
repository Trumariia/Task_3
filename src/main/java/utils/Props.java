package utils;

import java.io.IOException;
import java.util.Properties;

public class Props {
    private static final Properties properties = new Properties();

    private static void initProps() {
        try {
            properties.load(Thread.currentThread().getContextClassLoader().getResourceAsStream("config.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String name) {
        if (properties.isEmpty()) {
            initProps();
        }
        return properties.getProperty(name);
    }
}
