package com.store.qa.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiClient {

    static {
        RestAssured.baseURI = ConfigReader.get("base.url");
    }

    public static Response getProducts() {
        return given()
                .header("Accept", "application/json")
                .when()
                .get("/products")
                .then()
                .extract()
                .response();
    }

    public static Response getProductById(int id) {
        return given()
                .header("Accept", "application/json")
                .when()
                .get("/products/" + id)
                .then()
                .extract()
                .response();
    }
}
