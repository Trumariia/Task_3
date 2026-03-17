package data;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public interface Urls {
    String REGISTER_PAGE_URL = "https://stellarburgers.education-services.ru/register";
    String LOGIN_PAGE_URL = "https://stellarburgers.education-services.ru/login";
    String BASE_URL = "https://stellarburgers.education-services.ru/";
    String FORGOT_PASSWORD_PAGE_URL = "https://stellarburgers.education-services.ru/forgot-password";
    String PROFILE_URL = "https://stellarburgers.education-services.ru/account/profile";
    String USER_REGISTER = "api/auth/register";
    String USER = "api/auth/user";
    String USER_AUTH = "/api/auth/login";
    String WRONG_PASSWORD_MESSAGE = "Некорректный пароль";

    static RequestSpecification spec() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .log()
                .all();
    }
}
