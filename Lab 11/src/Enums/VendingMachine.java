package Enums;


import java.io.PrintStream;

public class VendingMachine {

    private double currentBalance;
    VendingMachine() {
        this.currentBalance = 0.0;
    }

    public void start() {
        System.out.println("THE MENU:");
        for (Drinks drink: Drinks.values()) {
            PrintStream printf = System.out.printf("%s - $%f%n", drink.getName(), drink.getPrice());
        }
        System.out.printf("Текущий баланс: $%.2f%n", currentBalance);


    }


}
