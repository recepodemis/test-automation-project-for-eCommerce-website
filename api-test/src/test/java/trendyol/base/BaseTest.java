package trendyol.base;

import com.trendyol.clients.AuthClient;
import com.trendyol.models.request.login.LoginRequest;
import com.trendyol.utils.ConfigReader;
import io.restassured.RestAssured;
import lombok.extern.slf4j.Slf4j;


@Slf4j
public class BaseTest {
    protected static String baseUrl;
    protected static String token;

    static {
        baseUrl = ConfigReader.get("baseUrl");
        RestAssured.baseURI = baseUrl;
    }

    protected static String getToken() {
        if (token == null) {
            LoginRequest loginRequest = LoginRequest.builder()
                    .username(ConfigReader.get("username"))
                    .password(ConfigReader.get("password"))
                    .build();
            AuthClient authClient = new AuthClient();
            token = authClient.getToken(loginRequest);
            log.info("retrieved token: {}", token);
        }
        return token;
    }
}
