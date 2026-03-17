package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.PageUtil;

public class ProfilePage {
    private static final By BURGER_LOGO = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");
    private static final By CONSTRUCTOR_BUTTON = By.xpath(".//p[text()='Конструктор']");
    private static final By EXIT_BUTTON = By.xpath(".//button[text()='Выход']");
    private final WebDriver driver;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку Конструктор")
    public void clickConstructorButton() {
        driver.findElement(CONSTRUCTOR_BUTTON).click();
    }

    @Step("Нажать кнопку логотипа в шапке страницы")
    public void clickLogo() {
        driver.findElement(BURGER_LOGO).click();
    }

    @Step("Нажать кнопку Выход в личном кабинете")
    public void clickExitButton() {
        PageUtil.waitForClickable(EXIT_BUTTON, 15, driver);
        driver.findElement(EXIT_BUTTON).click();
    }
}
