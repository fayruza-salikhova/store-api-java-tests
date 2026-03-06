package com.store.qa.specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public class ResponseSpecs {
    public static ResponseSpecification createdResponse =
            new ResponseSpecBuilder()
                    .expectStatusCode(201)
                    .expectContentType(ContentType.JSON)
                    .expectResponseTime(lessThan(3000L))
                    .build();
}
