import data.UserMethods;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.ProfilePage;
import java.time.Duration;
import static data.Urls.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProfilePageTest extends BaseTest {

    @Test
    @DisplayName("Пользователь авторизован")
    @Description("При клике на кнопку личный кабинет переход на страницу профиля")
    public void checkUserWithAuthClickProfileButton() {
        UserMethods.createUser(user);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage().authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        mainPage.buttonProfileClick();
        (new WebDriverWait(driver, Duration.ofSeconds(15))).until(ExpectedConditions.urlToBe(PROFILE_URL));
        assertEquals(PROFILE_URL,driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Переход из личного кабинета на «Конструктор»")
    @Description("Переход из личного кабинета в конструктор")
    public void checkClickConstructorButton() {
        UserMethods.createUser(user);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage().authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        mainPage.buttonProfileClick();
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickConstructorButton();
        (new WebDriverWait(driver, Duration.ofSeconds(15))).until(ExpectedConditions.urlToBe(BASE_URL));
        assertEquals(BASE_URL,driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Страница профиля. Клик по лого - переход на главную")
    @Description("При клике по логотипу переход на страницу профиля")
    public void checkClickLogo() {
        UserMethods.createUser(user);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage().authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        mainPage.buttonProfileClick();
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogo();
        (new WebDriverWait(driver, Duration.ofSeconds(15))).until(ExpectedConditions.urlToBe(BASE_URL));
        assertEquals(BASE_URL,driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Страница профиля. Разлогинивание.")
    @Description("При клике по кнопке Выход - разлогинивание и переход на страницу Логина.")
    public void checkClickExitButton() {
        UserMethods.createUser(user);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage().authorization(user.getEmail(), user.getPassword());
        loginPage.clickEnterButton();
        MainPage mainPage = new MainPage(driver);
        mainPage.buttonProfileClick();
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickExitButton();
        (new WebDriverWait(driver, Duration.ofSeconds(15))).until(ExpectedConditions.urlToBe(LOGIN_PAGE_URL));
        assertEquals(LOGIN_PAGE_URL,driver.getCurrentUrl());
    }
}
