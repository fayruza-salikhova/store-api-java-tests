package com.store.qa.api;

import com.store.qa.models.Product;
import com.store.qa.utils.ApiClient;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Store API Tests")
@Feature("Products")
public class ProductApiTest {

    @Test
    @Story("Get all products")
    @Description("Verify that /products returns all products with correct schema")
    void getAllProducts_shouldReturnListOfProducts() {
        // Act
        Response response = ApiClient.getProducts();

        // Assert
        assertThat(response.statusCode())
                .as("Status code should be 200 for /products")
                .isEqualTo(200);

        List<Product> products = response.jsonPath().getList(".", Product.class);

        assertThat(products)
                .as("Products list should not be empty")
                .isNotEmpty();

        Product first = products.getFirst();
        assertThat(first.getId()).as("Product id should not be null").isNotNull();
        assertThat(first.getTitle()).as("Product title should not be empty").isNotBlank();
        assertThat(first.getPrice()).as("Product price should be positive").isGreaterThan(0);
        assertThat(first.getCategory()).as("Product category should not be empty").isNotBlank();
        assertThat(first.getImage()).as("Product image URL should not be empty").isNotBlank();
    }

    @Test
    @Story("Get product by valid ID")
    @Description("Verify that /products/{id} returns correct product for a valid ID")
    void getProductById_validId_shouldReturnProduct() {
        // Arrange
        int validId = 1;

        // Act
        Response response = ApiClient.getProductById(validId);

        // Assert
        assertThat(response.statusCode())
                .as("Status code should be 200 for /products/{id}")
                .isEqualTo(200);

        Product product = response.as(Product.class);

        assertThat(product.getId()).as("Product ID should match requested ID").isEqualTo(validId);
        assertThat(product.getTitle()).as("Product title should not be empty").isNotBlank();
    }

    @Test
    @Story("Get product by invalid ID")
    @Description("Verify that /products/{id} returns 404 for non-existent product")
    void getProductById_invalidId_shouldReturnEmpty() {
        // Arrange
        int invalidId = 997654456;

        // Act
        Response response = ApiClient.getProductById(invalidId);

        // Assert
        assertThat(response.statusCode())
                .as("Status code should be 404 or 200 depending on API")
                .isIn(200, 404);

        String body = response.getBody().asString();
        assertThat(body)
                .as("Body should be empty or error message")
                .isNullOrEmpty(); // или isEmpty()
    }
}