package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddUserTest {
    Faker faker = new Faker();
    String randomName = faker.name().firstName();
    String randomLastName = faker.name().lastName();

    private final String randomEmail = "test"+ randomName +"@test.com";

    @Test
    void addsAUser() {
        String payload = """
                {
                    "firstName": "%s",
                    "lastName": "%s",
                    "email": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomName, randomLastName, randomEmail);

        System.out.println("Payload: " + payload);

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("https://thinking-tester-contact-list.herokuapp.com/users");

        assertEquals(201, response.statusCode(), "User creation should return HTTP 201");
        assertEquals(randomName, response.jsonPath().getString("user.firstName"), "Unexpected firstName in the response");
        assertEquals(randomLastName, response.jsonPath().getString("user.lastName"), "Unexpected lastName in the response");
    }
}
