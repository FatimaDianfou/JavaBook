package com.fatimadiallo.car;

public class CarDao {

    private static final Car[] cars;

    static {
        cars = new Car[]{
                new Car(1, Brand.TOYOTA, "Corolla", false, true),
                new Car(2, Brand.TESLA, "Model 3", true, true),
                new Car(3, Brand.BMW, "i8", true, true),
                new Car(4, Brand.MERCEDES, "C200", false, true),
                new Car(5, Brand.AUDI, "e-tron", true, true)
        };
    }

    public Car[] getCars() {
        return cars;
    }
}
