package org.example.users;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.datafaker.Faker;
import org.example.config.TestConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsersTest {
    Faker faker = new Faker();
    String randomName = "";
    String randomLastName = "";
    String randomEmail = "";
    RequestSpecification requestSpec;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = TestConfig.baseUri();
        requestSpec = RestAssured.given().contentType(ContentType.JSON);
        randomName = faker.name().firstName();
        randomLastName = faker.name().lastName();
        randomEmail = ("test" + randomName + "@" + randomLastName + ".com").toLowerCase();

    }
    @Test
    @DisplayName("create a new user and return code 201")
    void createUser() {
        String payload = """
                {
                    "firstName": "%s",
                    "lastName": "%s",
                    "email": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomName, randomLastName, randomEmail);

        System.out.println("Payload: " + payload);

        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(201, response.statusCode(), "User creation should return HTTP 201");
        assertEquals(randomName, response.jsonPath().getString("user.firstName"), "Unexpected firstName in the response");
        assertEquals(randomLastName, response.jsonPath().getString("user.lastName"), "Unexpected lastName in the response");
        assertEquals(randomEmail, response.jsonPath().getString("user.email"), "Unexpected email in the response");
        assertFalse(response.jsonPath().getString("token").isBlank(),"Token was not returned in the response");
    }

    @Test
    @DisplayName("returns 400 when the email already exists")
    void userAlreadyExists() {
        String payload = """
                {
                    "firstName": "%s",
                    "lastName": "%s",
                    "email": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomName, randomLastName, randomEmail);

        // First request to create the user
        requestSpec
                .body(payload)
                .when()
                .post("/users");

        // Second request with the same email to test duplicate user creation
        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(400, response.statusCode(), "Creating a user with an existing email should return HTTP 400");
    }

    @Test
    @DisplayName("create a new user without the first name")
    void createUserWithoutName() {
        String payload = """
                {
                    "lastName": "%s",
                    "email": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomLastName, randomEmail);

        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(400, response.statusCode(), "Creating a user without a first name should return HTTP 400");
    }

    @Test
    @DisplayName("create a new user without the lastname name")
    void createUserWithoutLastName() {
        String payload = """
                {
                    "firstName": "%s",
                    "email": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomName, randomEmail);

        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(400, response.statusCode(), "Creating a user without a last name should return HTTP 400");
    }

    @Test
    @DisplayName("create a new user without the password")
    void createUserWithoutPassword() {
        String payload = """
                {
                    "firstName": "%s",
                    "lastName": "%s",
                    "email": "%s"
                }
                """.formatted(randomName, randomLastName, randomEmail);

        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(400, response.statusCode(), "Creating a user without a password should return HTTP 400");
    }

    @Test
    @DisplayName("create a new user without the email")
    void createUserWithoutEmail() {
        String payload = """
                {
                    "firstName": "%s",
                    "lastName": "%s",
                    "password": "myPassword"
                }
                """.formatted(randomName, randomLastName);

        Response response = requestSpec
                .body(payload)
                .when()
                .post("/users");

        assertEquals(400, response.statusCode(), "Creating a user without an email should return HTTP 400");
    }
}
