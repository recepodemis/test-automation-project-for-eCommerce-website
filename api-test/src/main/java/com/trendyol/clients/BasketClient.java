package com.trendyol.clients;

import com.trendyol.constants.Route;
import com.trendyol.models.request.basket.BasketPostRequest;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class BasketClient {

    private static final Logger logger = LoggerFactory.getLogger(BasketClient.class);

    @Step("Send POST request to add products to basket")
    public Response addProducts(String token, List<BasketPostRequest> products) {
        logger.debug("Adding {} products to basket", products.size());
        logger.trace("Product details: {}", products);
        String url =  Route.BASKET_PRODUCT;
        Response response = RestAssured.given()
                .spec(BaseApiClient.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .body(products)
                .when()
                .post(url);

        logger.info("Post Basket Response status: {}, Time: {}ms", response.getStatusCode(), response.getTime());
        if (response.getStatusCode() >= 400) {
            logger.warn("Post Basket Request failed: {}", response.asString());
        }
        return response;
    }

    @Step("Send GET request to retrieve basket details")
    public Response getBasketProducts(String token, String productIds, String merchantId) {
        logger.info("Sending GET request to retrieve basket for productIds: {} | merchantId: {}", productIds, merchantId);
        String url =  Route.BASKET_PRODUCTS;
        Response response = RestAssured.given()
                .spec(BaseApiClient.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .queryParam("productIds", productIds)
                .queryParam("merchantId", merchantId)
                .when()
                .get(url);

        logger.info("Get Basket Response status: {}, Time: {}ms", response.getStatusCode(), response.getTime());
        if (response.getStatusCode() >= 400) {
            logger.warn("Get Basket Request failed: {}", response.asString());
        }
        return response;
    }

    @Step("Send PUT request to update basket product(s)")
    public Response updateBasket(String token, List<BasketPostRequest> updatedProducts) {
        logger.info("Sending PUT request to update {} product(s) in basket", updatedProducts.size());
        String url = Route.BASKET_PRODUCT;
        Response response = RestAssured.given()
                .spec(BaseApiClient.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .body(updatedProducts)
                .when()
                .put(url);

        logger.info("Put Basket Response status: {}, Time: {}ms", response.getStatusCode(), response.getTime());
        if (response.getStatusCode() >= 400) {
            logger.warn("Put Basket Request failed: {}", response.asString());
        }
        return response;
    }
}
