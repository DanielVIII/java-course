package edu.dvgups.order;

@FunctionalInterface
public interface Calculation {

    double calculate(Order order);
}