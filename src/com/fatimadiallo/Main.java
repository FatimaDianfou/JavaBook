package com.fatimadiallo;

import com.fatimadiallo.user.UserDao;
import com.fatimadiallo.user.UserService;
import com.fatimadiallo.car.CarDao;
import com.fatimadiallo.car.CarService;
import com.fatimadiallo.booking.BookingDao;
import com.fatimadiallo.booking.BookingService;

import java.util.Scanner;
import java.util.UUID;


public class Main {

    public static void main(String[] args) {


        UserDao userDao = new UserDao();
        CarDao carDao = new CarDao();
        BookingDao bookingDao = new BookingDao();


        UserService userService = new UserService(userDao);
        CarService carService = new CarService(carDao);
        BookingService bookingService = new BookingService(bookingDao, carService, userService);


        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n=== Car Booking System ===");
            System.out.println("1 - Book Car");
            System.out.println("2 - View All User Booked Cars");
            System.out.println("3 - View All Bookings");
            System.out.println("4 - View Available Cars");
            System.out.println("5 - View Available Electric Cars");
            System.out.println("6 - View all users");
            System.out.println("7 - Exit");
            System.out.print("Choice an option: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":

                    System.out.print("Entrez l'UUID de l'utilisateur: ");
                    String userIdStr = scanner.nextLine();
                    UUID userId;
                    try {
                        userId = UUID.fromString(userIdStr);
                    } catch (IllegalArgumentException e) {
                        System.out.println("UUID invalide !");
                        break;
                    }

                    System.out.print("Entrez l'ID de la voiture à réserver: ");
                    int carId;
                    try {
                        carId = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("ID voiture invalide !");
                        break;
                    }

                    bookingService.bookCar(userId, carId);
                    break;

                case "2":

                    System.out.print("Entrez l'UUID de l'utilisateur: ");
                    try {
                        UUID id = UUID.fromString(scanner.nextLine());
                        bookingService.displayUserBookings(id);
                    } catch (IllegalArgumentException e) {
                        System.out.println("UUID invalide !");
                    }
                    break;

                case "3":

                    bookingService.displayAllBookings();
                    break;

                case "4":

                    carService.displayAvailableCars();
                    break;

                case "5":

                    carService.displayAvailableElectricCars();
                    break;

                case "6":

                    userService.displayAllUsers();
                    break;

                case "7":

                    System.out.println("Au revoir !");
                    running = false;
                    break;

                default:
                    System.out.println("Option invalide, réessayez.");
            }
        }


        scanner.close();
    }
}
