package com.booker.demo.utils;

import com.booker.demo.models.Booking;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class BookingDataUtil {

    public static Booking readBooking(String jsonPath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(jsonPath), Booking.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read booking JSON: " + jsonPath, e);
        }
    }
}
