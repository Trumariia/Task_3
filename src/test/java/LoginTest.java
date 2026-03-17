import data.UserMethods;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.LoginPage;
import pageobject.ForgotPasswordPage;
import pageobject.MainPage;
import pageobject.RegistrationPage;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Если пользователь не авторизован, он видит кнопку Войти в аккаунт")
    public void checkTextOnButtonCreateOrderUserNotAuth() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        String buttonText = mainPage.buttonCreateOrderGetText();
        assertEquals("Войти в аккаунт",buttonText,"Текст на кнопке неверный");
    }

    @Test
    @DisplayName("Вход через кнопку Личный кабинет")
    @Description("Успешная авторизация пользователя через кнопку Личный кабинет")
    public void checkSuccessLoginFromMainPageButtonProfile() {
        UserMethods.createUser(user);
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.buttonProfileClick();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        String buttonText = mainPage.buttonCreateOrderGetText();
        assertEquals("Оформить заказ",buttonText,"Текст на кнопке неверный");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Успешная авторизация пользователя через кнопку Войти в форме регистрации")
    public void checkSuccessLoginFromRegistrationPageButtonEnter() {
        UserMethods.createUser(user);
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegisterPage()
                .clickEnterButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        String buttonText = mainPage.buttonCreateOrderGetText();
        assertEquals("Оформить заказ",buttonText,"Текст на кнопке неверный");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Успешная авторизация пользователя через кнопку в форме восстановления пароля")
    public void checkSuccessLoginFromForgotPasswordPageButtonEnter() {
        UserMethods.createUser(user);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.openForgotPasswordPage().clickEnterButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        String buttonText = mainPage.buttonCreateOrderGetText();
        assertEquals("Оформить заказ",buttonText,"Текст на кнопке неверный");
    }
}
