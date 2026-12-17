package edu.dvgups.order;

@FunctionalInterface
public interface Calculation<T> {
    double calculate(T item);
}