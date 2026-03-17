package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.PageUtil;
import static data.Urls.FORGOT_PASSWORD_PAGE_URL;

public class ForgotPasswordPage {
    private static final By LOGIN_ENTER_BUTTON = By.xpath(".//*[text()='Войти']");

    private final WebDriver driver;

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываем страницу - Восстановление пароля")
    public ForgotPasswordPage openForgotPasswordPage() {
        driver.get(FORGOT_PASSWORD_PAGE_URL);
        PageUtil.waitFor(FORGOT_PASSWORD_PAGE_URL, 15, driver);
        return this;
    }

    @Step("Нажимаем кнопку - Войти - на странице Восстановления пароля")
    public void clickEnterButton() {
        driver.findElement(LOGIN_ENTER_BUTTON).click();
    }
}
