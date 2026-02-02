package com.fatimadiallo.booking;

import java.util.UUID;


public class BookingDao {


    private static final int MAX_BOOKINGS = 100;


    private final Booking[] bookings;


    private int count = 0;

    public BookingDao() {
        bookings = new Booking[MAX_BOOKINGS];
    }


    public void addBooking(Booking booking) {
        if (count < MAX_BOOKINGS) {
            bookings[count] = booking;
            count++;
        } else {
            System.out.println("Maximum booking capacity reached. !");
        }
    }


    public Booking[] getBookings() {
        Booking[] currentBookings = new Booking[count];
        System.arraycopy(bookings, 0, currentBookings, 0, count);
        return currentBookings;
    }
}
