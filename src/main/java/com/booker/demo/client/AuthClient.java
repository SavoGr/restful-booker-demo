package com.booker.demo.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.booker.demo.models.AuthRequest;
import static io.restassured.RestAssured.given;

public class AuthClient {
    static {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }

    public String getToken(String username, String password) {
        AuthRequest auth = new AuthRequest(username, password);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(auth)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract().response();

        return response.jsonPath().getString("token");
    }
}
