package presentation;

import model.Computer;

public class main_computer {
    static void main() {
        Computer computer = new Computer();
        System.out.println("[Using basePrice only]");
        System.out.println("Final Price = " + computer.calculatePrice(1000));
        System.out.println();
        System.out.println("[Using basePrice + tax]");
        System.out.println("Final Price = " + computer.calculatePrice(1000,0.1));
        System.out.println();
        System.out.println("[Using basePrice + tax + discount]");
        System.out.println("Final Price = " + computer.calculatePrice(1000,0.1,0.05));

    }
}
