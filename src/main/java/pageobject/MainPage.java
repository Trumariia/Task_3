package pageobject;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.PageUtil;
import static data.Urls.*;

public class MainPage {
    private static final By PROFILE_BUTTON = By.xpath(".//p[text()='Личный Кабинет']");
    private static final By ORDER_BUTTON = By.xpath(".//div[@class='BurgerConstructor_basket__container__2fUl3 mt-10']/button");
    private static final By MENU_BUN_BUTTON = By.xpath(".//span[text()='Булки']");
    private static final By MENU_FILLINGS_BUTTON = By.xpath(".//span[text()='Начинки']");
    private static final By MENU_SAUCE_BUTTON = By.xpath(".//span[text()='Соусы']");
    private static final By MENU_IN_FOCUS = By.cssSelector("div.tab_tab__1SPyG.tab_tab_type_current__2BEPc.pt-4.pr-10.pb-4.pl-10");
    private final WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу Главная")
    public void openMainPage() {
        driver.get(BASE_URL);
        PageUtil.waitFor(BASE_URL, 15, driver);
    }

    @Step("Извлечь текст на кнопке Оформить заказ")
    public String buttonCreateOrderGetText() {
        PageUtil.waitForVisible(ORDER_BUTTON, 15, driver);
        return driver.findElement(ORDER_BUTTON).getText();
    }

    @Step("Клик по кнопке Личный кабинет")
    public void buttonProfileClick() {
        driver.findElement(PROFILE_BUTTON).click();
    }

    @Step("Клик на Булки")
    public void clickMenuBun() {
        PageUtil.waitForClickable(MENU_BUN_BUTTON, 15, driver);
        WebElement menuBunButton = driver.findElement(MENU_BUN_BUTTON);
        menuBunButton.click();
        PageUtil.wait(1);
    }

    @Step("Клик на Соусы")
    public void clickMenuSauce() {
        PageUtil.waitForClickable(MENU_SAUCE_BUTTON, 15, driver);
        driver.findElement(MENU_SAUCE_BUTTON).click();
    }

    @Step("Клик на Начинки")
    public void clickMenuFillings() {
        driver.findElement(MENU_FILLINGS_BUTTON).click();
    }

    @Step("Проверить текст текущего меню")
    public String getTextFromSelectedMenu() {
        return driver.findElement(MENU_IN_FOCUS).getText();
    }
}
