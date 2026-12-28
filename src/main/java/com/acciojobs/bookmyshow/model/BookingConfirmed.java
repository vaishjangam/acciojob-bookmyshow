package com.acciojobs.bookmyshow.model;

import java.util.List;

public record BookingConfirmed(String ref,
                              String email,
                              String movie,
                              String theatre,
                              String startAt,
                              List<String> seats,
                              int totRupees
                              ){
    public static final String TOPIC = "bookmyshow-booking-confirmed-v1";
}
