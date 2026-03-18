import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WithoutLoginTest extends BaseTest {
    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Если пользователь не авторизован, он видит кнопку Войти в аккаунт")
    public void checkTextOnButtonCreateOrderUserNotAuth() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        String buttonText = mainPage.buttonCreateOrderGetText();
        assertEquals("Войти в аккаунт",buttonText,"Текст на кнопке неверный");
    }
}
