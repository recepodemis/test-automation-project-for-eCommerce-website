package trendyol.tests.basket;

import com.trendyol.clients.BasketClient;
import com.trendyol.constants.ErrorMessage;
import com.trendyol.constants.HttpStatus;
import com.trendyol.models.request.basket.BasketPostRequest;
import com.trendyol.models.response.ErrorResponse;
import com.trendyol.utils.TestData;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import trendyol.base.BaseTest;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Basket Management")
@Feature("Update Basket Products")
@Story("Update product quantities or details")
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
class UpdateProductTest extends BaseTest {

    @Test
    @DisplayName("Update valid basket products")
    @Severity(SeverityLevel.CRITICAL)
    void updateValidProducts() {
        Allure.step("Test: Update valid basket products");

        BasketClient basketClient = new BasketClient();
        List<BasketPostRequest> products = List.of(TestData.validProduct1(), TestData.validProduct2());

        Allure.step("Send PUT request to update valid products in basket");
        Response response = basketClient.updateBasket(token, products);

        Allure.step("Validate response status code");
        response.then().statusCode(HttpStatus.SC_NO_CONTENT);
    }

    @Test
    @DisplayName("Update invalid basket product")
    @Severity(SeverityLevel.NORMAL)
    void updateInvalidProduct() {
        Allure.step("Test: Update invalid basket product");

        BasketClient basketClient = new BasketClient();
        List<BasketPostRequest> invalidProducts = List.of(TestData.invalidProduct());

        Allure.step("Send PUT request with invalid product");
        Response response = basketClient.updateBasket(token, invalidProducts);

        Allure.step("Validate error response schema");
        response.then()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/basket/putResponse/update-invalid-product-id-error.json"));

        ErrorResponse errorResponse = response.as(ErrorResponse.class);
        String message = errorResponse.getErrors().getFirst().getMessage();

        Allure.step("Validate error message content");
        assertEquals(ErrorMessage.INVALID_PRODUCT_ID + TestData.invalidProduct().getProductId(), message);
    }

}
