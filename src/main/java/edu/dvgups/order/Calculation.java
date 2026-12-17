package edu.dvgups.order;

@FunctionalInterface
public interface Calculation {
    long calculate(Order order); //
}