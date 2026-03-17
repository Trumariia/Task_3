import data.BrowserFactory;
import data.UserMethods;
import data.UserRandomizer;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import pojo.User;

public class BaseTest {
    User user;

    WebDriver driver;
    @BeforeEach
    @Step("Запускаем браузер и готовим рандомные данные для регистрации аккаунта")
    public void setUp() {
        driver = BrowserFactory.getDriver();
        user = UserRandomizer.getNewRandomUser();
    }

    @AfterEach
    @Step("Удаляем профиль пользователя и закрываем браузер")
    public void tearDown() {
        driver.quit();
    }
}
