package com.xavier.carRental;

public class Car {
    private int carId;
    private String make;
    private String model;
    private int year;
    private String numberPlate;
    private double rentalPrice;
    private boolean isAvailable;
    private carType carType;

    public carType getCarType() {
        return carType;
    }

    public void setCarType(carType carType) {
        this.carType = carType;
    }

    Car(int carId, String make, String model, int year, String numberPlate, double rentalPrice, carType carType){
        this.carId=carId;
        this.make=make;
        this.model=model;
        this.year=year;
        this.numberPlate=numberPlate;
        this.rentalPrice=rentalPrice;
        this.carType=carType;
        isAvailable=true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }
}

