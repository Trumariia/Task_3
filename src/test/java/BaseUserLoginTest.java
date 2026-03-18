import data.UserMethods;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;

public class BaseUserLoginTest extends BaseTest {
    protected Response loginResponse;

    @BeforeEach
    public void loginUser() {
        loginResponse = UserMethods.createUser(user);
        accessToken = UserMethods.extractAccessToken(loginResponse);
    }
}
