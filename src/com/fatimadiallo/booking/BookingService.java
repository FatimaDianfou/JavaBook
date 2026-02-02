package com.fatimadiallo.booking;

import com.fatimadiallo.car.Car;
import com.fatimadiallo.car.CarService;
import com.fatimadiallo.user.User;
import com.fatimadiallo.user.UserService;

import java.util.UUID;


public class BookingService {

    private final BookingDao bookingDao;
    private final CarService carService;
    private final UserService userService;

    public BookingService(BookingDao bookingDao, CarService carService, UserService userService) {
        this.bookingDao = bookingDao;
        this.carService = carService;
        this.userService = userService;
    }


    public void bookCar(UUID userId, int carId) {

        User user = userService.findUserById(userId);
        if (user == null) {
            System.out.println("Utilisateur non trouvé !");
            return;
        }

        Car car = carService.findCarById(carId);
        if (car == null) {
            System.out.println("Voiture non trouvée !");
            return;
        }

        if (!car.isAvailable()) {
            System.out.println("Cette voiture n'est pas disponible !");
            return;
        }


        car.setAvailable(false);


        Booking booking = new Booking(UUID.randomUUID(), user, car);
        bookingDao.addBooking(booking);

        System.out.println("Réservation réussie : " + booking);
    }


    public void displayAllBookings() {
        Booking[] bookings = bookingDao.getBookings();
        System.out.println("=== Toutes les réservations ===");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }


    public void displayUserBookings(UUID userId) {
        Booking[] bookings = bookingDao.getBookings();
        System.out.println("=== Réservations de l'utilisateur ===");
        for (Booking booking : bookings) {
            if (booking.getUser().getId().equals(userId)) {
                System.out.println(booking);
            }
        }
    }
}
