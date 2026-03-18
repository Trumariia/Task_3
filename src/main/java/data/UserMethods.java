package data;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import pojo.User;
import static data.Urls.*;

public class UserMethods {

    @Step("API Удаление пользователя")
    public static void deleteUser(String accessToken) {
        spec()
            .header("Authorization", accessToken)
            .when()
            .delete(USER);
    }

    @Step("API Создание нового пользователя")
    public static Response createUser(User user) {
        return spec()
            .body(user)
            .when()
            .post(USER_REGISTER);
    }

    public static String extractAccessToken(Response response) {
        return response.then().log().all().extract().path("accessToken").toString();
    }
}
