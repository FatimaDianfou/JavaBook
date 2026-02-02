package com.fatimadiallo.booking;

import com.fatimadiallo.car.Car;
import com.fatimadiallo.user.User;

import java.util.UUID;


public class Booking {


    private final UUID id;


    private final User user;

    // Voiture réservée
    private final Car car;


    public Booking(UUID id, User user, Car car) {
        this.id = id;
        this.user = user;
        this.car = car;
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Car getCar() {
        return car;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", user=" + user.getName() +
                ", car=" + car.getBrand() + " " + car.getModel() +
                '}';
    }
}
