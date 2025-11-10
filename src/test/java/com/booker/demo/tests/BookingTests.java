package com.booker.demo.tests;
import com.booker.demo.models.Booking;
import com.booker.demo.models.BookingDates;
import com.booker.demo.models.BookingResponse;
import com.booker.demo.utils.JsonDataReader;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.testng.Assert.*;

public class BookingTests extends  BaseTest {

    @Test
    public void testCreateBooking() {

        // Create booking (POST /booking)
        Response createResp = bookingClient.createBooking(booking);
        assertEquals(createResp.getStatusCode(), 200, "Booking creation failed");

        BookingResponse bookingResp = createResp.as(BookingResponse.class);
        int bookingId = bookingResp.getBookingid();
        assertTrue(bookingId > 0, "Booking ID should be greater than 0");
    }

    @Test
    public void testGetBookingById() {
        int bookingId = 3123; // Fixed ID for testing

        // Retrieve booking by ID
        Response getResp = bookingClient.getBookingById(bookingId);
        assertEquals(getResp.getStatusCode(), 200, "Booking retrieval failed");

        // Deserialize response into Booking object
        Booking retrievedBooking = getResp.as(Booking.class);

        // Read expected booking from JSON
        Booking expectedBooking = JsonDataReader.readJson("src/test/resources/getBookingByIdData.json", Booking.class);

        // Assertions
        assertEquals(retrievedBooking.getFirstname(), expectedBooking.getFirstname(), "Firstname should match");
        assertEquals(retrievedBooking.getLastname(), expectedBooking.getLastname(), "Lastname should match");
        assertEquals(retrievedBooking.getTotalprice(), expectedBooking.getTotalprice(), "Total price should match");
        assertEquals(retrievedBooking.isDepositpaid(), expectedBooking.isDepositpaid(), "Deposit paid should match");

        assertNotNull(retrievedBooking.getBookingdates(), "Booking dates should not be null");
        assertEquals(retrievedBooking.getBookingdates().getCheckin(), expectedBooking.getBookingdates().getCheckin(), "Check-in date should match");
        assertEquals(retrievedBooking.getBookingdates().getCheckout(), expectedBooking.getBookingdates().getCheckout(), "Check-out date should match");

        assertEquals(retrievedBooking.getAdditionalneeds(), expectedBooking.getAdditionalneeds(), "Additional needs should match");
    }


    @Test
    public void testGetBookingById404() {
        int bookingId = 0; // Fixed ID for testing

        // Retrieve booking by ID
        Response getResp = bookingClient.getBookingById(bookingId);
        assertEquals(getResp.getStatusCode(), 404, "Got code other than 404 for non-existing booking");
    }

    @Test
    public void testUpdateBooking() {
        int bookingId = 2; // Fixed ID for update

        // Generate timestamp-based data
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        // Prepare updated booking data
        Booking updatedBooking = new Booking();
        updatedBooking.setFirstname("Jane_" + timestamp);
        updatedBooking.setLastname("Smith_" + timestamp);
        updatedBooking.setTotalprice(200);
        updatedBooking.setDepositpaid(false);

        BookingDates updatedDates = new BookingDates();
        updatedDates.setCheckin("2025-12-05");
        updatedDates.setCheckout("2025-12-15");
        updatedBooking.setBookingdates(updatedDates);

        updatedBooking.setAdditionalneeds("Lunch_" + timestamp);

        // Update booking (PUT /booking/{id})
        Response updateResp = bookingClient.updateBooking(bookingId, updatedBooking, token);
        assertEquals(updateResp.getStatusCode(), 200, "Booking update failed");

        Booking updatedResponse = updateResp.as(Booking.class);

        // Assertions: validate updated booking
        assertEquals(updatedResponse.getFirstname(), updatedBooking.getFirstname(), "First name updated");
        assertEquals(updatedResponse.getLastname(), updatedBooking.getLastname(), "Last name updated");
        assertEquals(updatedResponse.getTotalprice(), updatedBooking.getTotalprice(), "Total price updated");
        assertEquals(updatedResponse.isDepositpaid(), updatedBooking.isDepositpaid(), "Deposit paid updated");
        assertEquals(updatedResponse.getBookingdates().getCheckin(), updatedBooking.getBookingdates().getCheckin(), "Checkin date updated");
        assertEquals(updatedResponse.getBookingdates().getCheckout(), updatedBooking.getBookingdates().getCheckout(), "Checkout date updated");
        assertEquals(updatedResponse.getAdditionalneeds(), updatedBooking.getAdditionalneeds(), "Additional needs updated");
    }
}
