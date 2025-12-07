package com.trendyol.clients;

import com.trendyol.constants.Route;
import com.trendyol.models.request.login.LoginRequest;
import com.trendyol.models.response.login.LoginResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import lombok.extern.log4j.Log4j2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Log4j2
public class AuthClient {
    private static final Logger logger = LoggerFactory.getLogger(AuthClient.class);

    public Response login(LoginRequest request) {
        logger.info("Sending login request for user: {}", request.getUsername());
        String url = Route.AUTH_LOGIN;
        Response response = RestAssured.given()
                .spec(BaseApiClient.getBaseSpec())
                .body(request)
                .when()
                .post(url);

        logger.info("Login Response status: {}, Time: {}ms", response.getStatusCode(), response.getTime());

        if (response.getStatusCode() >= 400) {
            logger.error("Login Request failed: {}", response.asString());
        }
        return response;
    }

    public String getToken(LoginRequest request) {
        logger.info("Fetching access token...");
        Response response = login(request);
        LoginResponse loginResponse = response.as(LoginResponse.class);
        logger.info("Access token retrieved successfully");
        return loginResponse.getToken();
    }
}
