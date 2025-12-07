package trendyol.tests.auth;

import com.trendyol.clients.AuthClient;
import com.trendyol.constants.HttpStatus;
import com.trendyol.models.request.login.LoginRequest;
import com.trendyol.utils.TestData;
import io.qameta.allure.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import trendyol.base.BaseTest;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Epic("Authentication Tests")
@Feature("Login Feature")
@Severity(SeverityLevel.CRITICAL)
public class LoginTest extends BaseTest {

    @Test
    @Story("Successful login with valid credentials")
    @DisplayName("Login Success - Valid User")
    @Description("Verify that a user can successfully log in with valid credentials and receive a valid token.")
    void loginSuccess() {
        LoginRequest loginRequest = TestData.validLoginUser();

        Allure.step("Send POST request to auth/login with valid credentials");
        AuthClient authClient = new AuthClient();
        Response response = authClient.login(loginRequest);


        Allure.step("Validate response schema and status code");
        response.then()
                .statusCode(HttpStatus.SC_OK)
                .contentType(ContentType.JSON)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/login/login-success.json"));
        Allure.step("Response schema and status code successfully validated");
    }

    @Test
    @Story("Login failure with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Login Failure - Invalid User")
    @Description("Verify that login fails with incorrect credentials and returns 401 status code.")
    void loginFailure() {
        LoginRequest loginRequest = TestData.invalidLoginUser();

        Allure.step("Send POST request to auth/login with invalid credentials");
        AuthClient authClient = new AuthClient();
        Response response = authClient.login(loginRequest);

        Allure.step("Validate error response schema and status code");
        response.then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED)
                .contentType(ContentType.JSON)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/login/login-error.json"));
    }
}
