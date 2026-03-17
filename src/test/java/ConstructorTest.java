
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.MainPage;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Раздел Булки")
    @Description("Клик по кнопке Булки открывает булки")
    public void clickBuns() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickMenuSauce();
        mainPage.clickMenuBun();
        assertEquals("Булки", mainPage.getTextFromSelectedMenu());
    }

    @Test
    @DisplayName("Раздел Соусы")
    @Description("Клик по кнопке Соусы открывает соусы")
    public void clickSauce() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickMenuSauce();
        assertEquals("Соусы", mainPage.getTextFromSelectedMenu());
    }

    @Test
    @DisplayName("Раздел Начинки")
    @Description("Клик по кнопке Соусы открывает Начинки")
    public void clickFillings() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickMenuFillings();
        assertEquals("Начинки", mainPage.getTextFromSelectedMenu());
    }
}
