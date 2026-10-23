package edu.dvgups.order;

@FunctionalInterface
public interface Selection {

    boolean test(Order order);
}