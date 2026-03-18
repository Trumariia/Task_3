package pageobject;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.PageUtil;
import static data.Urls.*;

public class LoginPage {
    private static final By LOGIN_ENTER_BUTTON = By.xpath(".//*[text()='Войти']");
    private static final By LOGIN_EMAIL = By.xpath(".//label[text() = 'Email']/../input[contains(@name, 'name')]");
    private static final By LOGIN_PASSWORD = By.xpath(".//label[text() = 'Пароль']/../input[contains(@type, 'password')]");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываем страницу Вход")
    public LoginPage openLoginPage() {
        driver.get(LOGIN_PAGE_URL);
        PageUtil.waitFor(LOGIN_PAGE_URL, 15, driver);
        return this;
    }

    @Step("Заполняем e-mail и пароль Пользователя")
    public void authorization(String email, String password) {
        PageUtil.waitFor(LOGIN_PAGE_URL, 15, driver);
        driver.findElement(LOGIN_EMAIL).click();
        driver.findElement(LOGIN_EMAIL).sendKeys(email);
        driver.findElement(LOGIN_PASSWORD).click();
        driver.findElement(LOGIN_PASSWORD).sendKeys(password);
    }

    @Step("Нажимаем Войти на странице Вход (авторизация по e-mail и паролю)")
    public void clickEnterButton() {
        driver.findElement(LOGIN_ENTER_BUTTON).click();
    }
}