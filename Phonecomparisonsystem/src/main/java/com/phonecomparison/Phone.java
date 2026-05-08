package com.phonecomparison;

public class Phone {

    private String brand;
    private String model;
    private double price;
    private String specifications;

    // Constructor
    public Phone(String brand,
                 String model,
                 double price,
                 String specifications) {

        this.brand = brand;
        this.model = model;
        this.price = price;
        this.specifications = specifications;
    }

    // Getter Methods

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public String getSpecifications() {
        return specifications;
    }

    // Display Method

    public String displayPhone() {

        return "Brand: " + brand
                + "\nModel: " + model
                + "\nPrice: Rs." + price
                + "\nSpecifications: " + specifications;
    }
}