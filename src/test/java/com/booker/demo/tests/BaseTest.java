package com.booker.demo.tests;

import com.booker.demo.client.AuthClient;
import com.booker.demo.client.BookingClient;
import com.booker.demo.models.Booking;
import com.booker.demo.utils.JsonDataReader;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected BookingClient bookingClient;
    protected String token;
    protected AuthClient authClient;
    protected Booking booking;

    @BeforeClass
    public void setup() {
        bookingClient = new BookingClient();
        authClient = new AuthClient();
        token = authClient.getToken("admin", "password123");
        booking = JsonDataReader.readJson("src/test/resources/bookingData.json", Booking.class);
    }
}
