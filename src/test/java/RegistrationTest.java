import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.RegistrationPage;
import java.time.Duration;
import static data.Urls.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Успешная регистрация")
    public void successRegistrationWithAllCorrectFields() {
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegisterPage()
                .enterUserDataForRegistration(user)
                .clickRegistrationButton();
        (new WebDriverWait(driver, Duration.ofSeconds(15))).until(ExpectedConditions.urlToBe(LOGIN_PAGE_URL));
        assertEquals(LOGIN_PAGE_URL,driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Ошибка для некорректного пароля. Минимальный пароль — шесть символов")
    @Description("Регистрация пользователя с паролем в 5 символов")
    public void RegistrationWithPasswordFiveSymbolsMistakeMessage() {
        RegistrationPage registrationPage = new RegistrationPage(driver);
        //изменили пароль
        user.setPassword("12345");
        registrationPage.openRegisterPage()
                .enterUserDataForRegistration(user);
        //запомнили текст ошибки
        String mistake = registrationPage.passwordMistakeGetText();
        //проверка
        assertEquals(WRONG_PASSWORD_MESSAGE,mistake,"Текст ошибки поля Пароль не соответствует требованиям");
    }
}