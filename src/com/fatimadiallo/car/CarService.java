package com.fatimadiallo.car;

public class CarService {

    private final CarDao carDao;

    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public void displayAvailableCars() {
        System.out.println("=== Voitures disponibles ===");
        for (Car car : carDao.getCars()) {
            if (car.isAvailable()) {
                System.out.println(car);
            }
        }
    }

    public void displayAvailableElectricCars() {
        System.out.println("=== Voitures électriques disponibles ===");
        for (Car car : carDao.getCars()) {
            if (car.isAvailable() && car.isElectric()) {
                System.out.println(car);
            }
        }
    }

    public Car findCarById(int id) {
        for (Car car : carDao.getCars()) {
            if (car.getId() == id) {
                return car;
            }
        }
        return null;
    }
}
