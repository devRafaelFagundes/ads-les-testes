package br.edu.ifpb.product;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ProductBackendIntegrationTest {

    @LocalServerPort
    private int port;

    @Test
    void shouldCreateProductThroughApi() {
        RestAssured.port = port;
        String body = "{ \"name\": \"Monitor\", \"price\": 1200.0 }";
        given().contentType("application/json")
                .body(body)
        .when().post("/products")
        .then().statusCode(200)
                .body("name", equalTo("Monitor"))
                .body("price", equalTo(1200.0f));
    }
}
