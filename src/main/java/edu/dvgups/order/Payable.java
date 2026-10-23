package edu.dvgups.order;

public interface Payable {

    double amountToPay();

    default boolean isPaid() {
        return amountToPay() <= 0.0;
    }
}