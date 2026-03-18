package data;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.Augmenter;
import utils.Props;
import java.io.File;

/**
 * Паттерн Фабрика:
 * реализуем выбор браузера yandex/chrome
 */
public class BrowserFactory {

    public static WebDriver getDriver() {

        WebDriver driver;
        String browserName = Props.getProperty("BROWSER").toLowerCase();

        ChromeOptions options = new ChromeOptions();
        switch (browserName) {
            case "chrome":
            case "":
                options.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(options);
                driver = new Augmenter().augment(driver);
                break;
            case "yandex":
                File file = new File("src/main/resources/yandexdriver.exe");
                String yandexDriverPath = file.getAbsolutePath();
                System.setProperty("webdriver.chrome.driver", yandexDriverPath);
                driver = new ChromeDriver(options);
                driver = new Augmenter().augment(driver);
                break;
            default:throw new RuntimeException("Incorrect BrowserName: "+browserName);
        }

        return driver;
    }
}
