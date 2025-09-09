package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        try {
            // Kaynak dosyayı classpath üzerinden oku
            InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");

            if (inputStream == null) {
                throw new RuntimeException("config.properties dosyası bulunamadı!");
            }

            properties = new Properties();
            properties.load(inputStream);
            inputStream.close();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("config.properties dosyası okunurken hata oluştu!", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
