package com.booker.demo.client;

import com.booker.demo.models.AuthRequest;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import com.booker.demo.models.Booking;

public class BookingClient {
    private final String BASE_URL = "https://restful-booker.herokuapp.com";

    /**
     * Creates an authentication token using provided username and password.
     *
     * @param username The username for authentication (e.g., "admin")
     * @param password The password for authentication (e.g., "password123")
     * @return Response containing the generated token
     */
    public Response createToken(String username, String password) {
        AuthRequest authRequest = new AuthRequest(username, password);

        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .extract()
                .response();
    }

    /**
     * Creates a new booking with the provided booking details.
     *
     * @param booking The booking object containing customer details, dates, and preferences
     * @return Response containing the booking ID and booking data
     */
    public Response createBooking(Booking booking) {
        return given()
                .header("Content-Type", "application/json")
                .body(booking)
                .when()
                .post(BASE_URL + "/booking")
                .then()
                .extract()
                .response();
    }

    /**
     * Retrieves a booking by its unique ID.
     *
     * @param id The booking ID to retrieve
     * @return Response containing the booking details for the given ID
     */
    public Response getBookingById(int id) {
        return given()
                .when()
                .get(BASE_URL + "/booking/" + id)
                .then()
                .extract()
                .response();
    }

    /**
     * Updates a booking using a token-based authentication header.
     *
     * @param bookingId The ID of the booking to update
     * @param booking   The updated booking data
     * @param token     The authentication token used for authorization
     * @return Response containing the updated booking details
     */
    public Response updateBooking(int bookingId, Booking booking, String token) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(booking)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .extract()
                .response();
    }
}
