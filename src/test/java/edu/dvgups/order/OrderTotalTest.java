package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class OrderTotalTest {

    @Test
    void retailTotalIncludesVatAndShipping() {
        Retail r = new Retail("R-1", 1000, 3);
        assertEquals(3900.0, r.total(), 1e-9);
    }

    @Test
    void wholesaleAppliesBulkDiscount() {
        Wholesale w = new Wholesale("W-1", 200, 150);
        assertEquals(27000.0, w.total(), 1e-9);
    }

    @Test
    void preorderPrepayIsThirtyPercent() {
        Preorder p = new Preorder("P-1", 5000, 2);
        assertEquals(10500.0, p.total(), 1e-9);
        assertEquals(3150.0, p.amountToPay(), 1e-9);
    }

    @Test
    void negativePriceRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Retail("R", -1, 1));
    }

    @Test
    void nonPositiveQuantityRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Preorder("P", 100, 0));
    }
}