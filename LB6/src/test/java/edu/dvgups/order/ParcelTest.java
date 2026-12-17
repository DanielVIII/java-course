package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ParcelTest {

    @Test
    void validParcelCreatedSuccessfully() throws OverweightException {
        Parcel p = new Parcel("123", 25.0);
        assertEquals("123", p.getTrackNumber());
        assertEquals(25.0, p.getWeight());
    }

    @Test
    void maxWeightAllowed() throws OverweightException {
        Parcel p = new Parcel("MAX", 50.0);
        assertEquals(50.0, p.getWeight());
    }

    @Test
    void negativeWeightThrowsException() {
        assertThrows(OverweightException.class, () -> new Parcel("NEG", -5.0));
    }

    @Test
    void zeroWeightThrowsException() {
        assertThrows(OverweightException.class, () -> new Parcel("ZERO", 0.0));
    }

    @Test
    void overweightThrowsException() {
        assertThrows(OverweightException.class, () -> new Parcel("OVER", 50.1));
    }
}