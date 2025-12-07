package trendyol.tests.basket;

import com.trendyol.clients.BasketClient;
import com.trendyol.constants.ErrorMessage;
import com.trendyol.constants.HttpStatus;
import com.trendyol.models.request.basket.BasketPostRequest;
import com.trendyol.models.response.ErrorResponse;
import com.trendyol.models.response.basket.BasketGetResponse;
import com.trendyol.utils.TestData;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import trendyol.base.BaseTest;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Basket Management")
@Feature("Get Products from Basket")
@TestMethodOrder(MethodOrderer.DisplayName.class)
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class GetProductTest extends BaseTest {

    @Test
    @DisplayName("Get valid products from basket")
    @Story("Retrieve basket details with valid product IDs")
    @Description("Validates the response for valid basket products request.")
    void getValidProducts() {
        Allure.step("Start test: getValidProducts");

        Allure.step("Retrieve authentication token");
        String token = getToken();

        Allure.step("Prepare valid product data");
        BasketPostRequest product1 = TestData.validProduct1();
        BasketPostRequest product2 = TestData.validProduct2();
        BasketClient basketClient = new BasketClient();

        Allure.step("Send GET request with valid productIds: "
                + product1.getProductId() + ", " + product2.getProductId());
        String productIds = product1.getProductId() + "," + product2.getProductId();
        String merchantId = product1.getMerchantId().toString();

        Response response = basketClient.getBasketProducts(token, productIds, merchantId);

        Allure.step("Validate successful response and status code = 200");
        response.then()
                .statusCode(HttpStatus.SC_OK)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/basket/getResponse/get-basket-products-success.json"));

        Allure.step("Deserialize and validate basket product details");
        BasketGetResponse[] getResponse = response.as(BasketGetResponse[].class);

        assertEquals(product1.getProductId(), getResponse[0].getProductId(), "First productId mismatch");
        assertEquals(product1.getMerchantId(), getResponse[0].getMerchantId(), "First merchantId mismatch");
        assertEquals(product2.getProductId(), getResponse[1].getProductId(), "Second productId mismatch");
        assertEquals(product2.getMerchantId(), getResponse[1].getMerchantId(), "Second merchantId mismatch");

        Allure.step("Assertions passed successfully for getValidProducts");
    }

    @Test
    @DisplayName("Get products with invalid productId")
    @Story("Retrieve basket with invalid productId")
    @Description("Ensures system returns proper validation error for invalid productId.")
    void getProductsWithInvalidProductId() {
        Allure.step("Start test: getProductsWithInvalidProductId");

        Allure.step("Retrieve authentication token");
        String token = getToken();

        Allure.step("Prepare invalid product data");
        BasketPostRequest product = TestData.invalidProduct();
        BasketClient basketClient = new BasketClient();

        Allure.step("Send GET request with invalid productId: " + product.getProductId());
        Response response = basketClient.getBasketProducts(
                token,
                product.getProductId().toString(),
                product.getMerchantId().toString()
        );

        Allure.step("Validate 400 Bad Request response and JSON schema");
        response.then()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/basket/getResponse/get-invalid-product-id-error.json"));

        Allure.step("Deserialize error response and verify message content");
        ErrorResponse errorResponse = response.as(ErrorResponse.class);
        String message = errorResponse.getErrors().getFirst().getMessage();

        assertEquals(ErrorMessage.INVALID_PRODUCT_ID + product.getProductId(), message);
        Allure.step("Assertion passed for invalid productId error message");
    }

    @Test
    @DisplayName("Get products without productId param")
    @Story("Retrieve basket with missing productId parameter")
    @Description("Ensures system handles missing productId query parameter properly.")
    void getProductsWithMissingProductId() {
        Allure.step("Start test: getProductsWithMissingProductId");

        Allure.step("Retrieve authentication token");
        String token = getToken();

        Allure.step("Prepare invalid product data (missing productId param)");
        BasketPostRequest product = TestData.invalidProduct();
        BasketClient basketClient = new BasketClient();

        Allure.step("Send GET request without productId parameter");
        Response response = basketClient.getBasketProducts(token, null, product.getMerchantId().toString());

        Allure.step("Validate 400 Bad Request response and JSON schema");
        response.then()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/basket/getResponse/get-invalid-product-id-error.json"));

        Allure.step("Deserialize error response and verify message content");
        ErrorResponse errorResponse = response.as(ErrorResponse.class);
        String message = errorResponse.getErrors().getFirst().getMessage();

        assertEquals(ErrorMessage.INVALID_PRODUCT_ID, message);
        Allure.step("Assertion passed for missing productId error message");
    }
}
