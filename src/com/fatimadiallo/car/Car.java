package com.fatimadiallo.car;

/**
 * Classe représentant une voiture
 */
public class Car {


    private final int id;


    private final Brand brand;


    private final String model;


    private final boolean isElectric;


    private boolean available;


    public Car(int id, Brand brand, String model, boolean isElectric, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.isElectric = isElectric;
        this.available = available;
    }


    public int getId() {
        return id;
    }

    public Brand getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", brand=" + brand +
                ", model='" + model + '\'' +
                ", electric=" + isElectric +
                ", available=" + available +
                '}';
    }
}
