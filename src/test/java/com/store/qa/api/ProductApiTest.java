package com.store.qa.api;

import com.store.qa.models.Product;
import com.store.qa.models.Rating;
import com.store.qa.specs.ResponseSpecs;
import com.store.qa.utils.ApiClient;
import com.store.qa.utils.TestDataFactory;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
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
        assertThat(response.statusCode()).as("Status code should be 200 for /products").isEqualTo(200);

        List<Product> products = response.jsonPath().getList(".", Product.class);

        assertThat(products).as("Products list should not be empty").isNotEmpty();

        Product firstProduct = products.getFirst();
        assertThat(firstProduct.getId()).as("Product id should not be null").isNotNull();
        assertThat(firstProduct.getTitle()).as("Product title should not be empty").isNotBlank();
        assertThat(firstProduct.getPrice()).as("Product price should be positive").isGreaterThan(0);
        assertThat(firstProduct.getCategory()).as("Product category should not be empty").isNotBlank();
        assertThat(firstProduct.getImage()).as("Product image URL should not be empty").isNotBlank();

        // Rating - nested object
        assertThat(firstProduct.getRating()).as("Product rating should not be null").isNotNull();

        assertThat(firstProduct.getRating().getRate()).as("Product rating rate should be between 0 and 5").isBetween(0.0, 5.0);

        assertThat(firstProduct.getRating().getCount()).as("Product rating count should be non-negative").isGreaterThanOrEqualTo(0);
    }

    @Test
    @Story("Get product by valid ID")
    @Description("Verify that /products/{id} returns correct product for a valid ID")
    void getProductById_validId_shouldReturnProduct() {
        // Arrange
        Product expectedProduct = TestDataFactory.product_ForTest_getProductById_validId_shouldReturnProduct();

        // Act
        Response response = ApiClient.getProductById(expectedProduct.getId());

        // Assert
        assertThat(response.statusCode()).as("Status code should be 200 for /products/{id}").isEqualTo(200);

        // Schema validation
        response.then().body(matchesJsonSchemaInClasspath("schemas/product-schema.json"));

        // JSON → POJO mapping
        Product actualProduct = response.as(Product.class);

        // Assert
        verifyProduct(actualProduct, expectedProduct);
        assertThat(actualProduct.getId()).as("Product ID should match requested ID").isEqualTo(expectedProduct.getId());
        // Rating - nested object
        verifyRating(actualProduct, expectedProduct);
    }

    @Test
    @Story("Get product by invalid ID")
    @Description("Verify that /products/{id} returns 200 for non-existent product")
    void getProductById_invalidId_shouldReturnEmpty() {
        // Arrange
        int invalidId = 997654456;

        // Act
        Response response = ApiClient.getProductById(invalidId);

        // Assert
        assertThat(response.statusCode()).as("Status code should be 200 for non-existent product").isEqualTo(200);

        String body = response.getBody().asString();
        assertThat(body).as("Body should be empty").isNullOrEmpty();
    }

    @Test
    @Story("Create product")
    @Description("Verify product creation")
    void createProduct_shouldReturnCreatedProduct() {
        // Arrange
        Product product = TestDataFactory.product_forTest_createProduct_shouldReturnCreatedProduct();

        // Act
        Response response = ApiClient.createProduct(product);

        // Check using ResponseSpecs: expectStatusCode, expectContentType, expectResponseTime
        response.then().spec(ResponseSpecs.createdResponse);

        // Schema validation
        response.then().body(matchesJsonSchemaInClasspath("schemas/product-schema.json"));

        // JSON → POJO mapping
        Product createdProduct = response.as(Product.class);

        // Assert
        verifyProduct(createdProduct, product);
    }

    @Step("Verify product fields")
    private void verifyProduct(Product actualProduct, Product expectedProduct) {
        assertThat(actualProduct).as("Product object should not be null").isNotNull();

        assertThat(actualProduct.getId()).as("Product id should not be null").isNotNull();

        assertThat(actualProduct.getTitle()).as("Product title should match").isEqualTo(expectedProduct.getTitle());

        assertThat(actualProduct.getPrice()).as("Product price should match").isEqualTo(expectedProduct.getPrice());

        assertThat(actualProduct.getDescription()).as("Product description should match").isEqualTo(expectedProduct.getDescription());

        assertThat(actualProduct.getCategory()).as("Product category should match").isEqualTo(expectedProduct.getCategory());

        assertThat(actualProduct.getImage()).as("Product image should match").isEqualTo(expectedProduct.getImage());
    }

    @Step("Verify product rating")
    private void verifyRating(Rating actual, Rating expected) {
        assertThat(actual)
                .as("Product rating should not be null")
                .isNotNull();

        assertThat(actual.getRate())
                .as("Product rating rate should match expected rating")
                .isEqualTo(expected.getRate());

        assertThat(actual.getCount())
                .as("Product rating count should match expected count")
                .isEqualTo(expected.getCount());
    }

    @Step("Verify rating for product id {actual.id}")
    private void verifyRating(Product actualProduct, Product expectedProduct) {
        verifyRating(actualProduct.getRating(), expectedProduct.getRating());
    }
}