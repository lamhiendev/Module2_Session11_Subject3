package model;

public class Computer {
    public double calculatePrice(double basePrice){
        return basePrice;
    }
    public double calculatePrice(double basePrice, double tax){
        return basePrice * (1+tax);
    }
    public double calculatePrice(double basePrice, double tax, double discount){
        return basePrice * (1+tax) * (1-discount);
    }
}
