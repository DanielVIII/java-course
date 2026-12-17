package edu.dvgups.order;

public interface Payable {
    long amountToPay(); //

    default boolean isPaid() {
        return amountToPay() <= 0L; // Изменили 0.0 на 0L
    }
}