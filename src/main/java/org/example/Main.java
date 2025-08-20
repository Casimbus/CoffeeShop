package org.example;

import coffee.order.CoffeeOrderBoard;
import coffee.order.Order;

public class Main {
    public static void main(String[] args) {
        CoffeeOrderBoard coffeeOrderBoard = new CoffeeOrderBoard();
        coffeeOrderBoard.add(new Order(1, "Peter"));
       coffeeOrderBoard.add(new Order(1, "Nina"));
        coffeeOrderBoard.add(new Order(27,"Alice"));
        coffeeOrderBoard.add(new Order(33,"Bulba"));
        coffeeOrderBoard.add(new Order(2,"Klim"));

        System.out.println(coffeeOrderBoard.draw());

        coffeeOrderBoard.deliver();
        coffeeOrderBoard.deliver(27);
        coffeeOrderBoard.deliver(270);
        coffeeOrderBoard.deliver();

        System.out.println(coffeeOrderBoard.draw());
    }
}