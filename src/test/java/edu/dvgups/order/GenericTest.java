package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GenericTest {

    @Test
    void ringBufferWorksCorrectly() {
        RingBuffer<Integer> rb = new RingBuffer<>(2);
        rb.put(1);
        rb.put(2);
        rb.put(3); // вытеснит 1
        assertEquals(2, rb.take());
        assertEquals(3, rb.take());
    }

    @Test
    void emptyRingBufferThrowsException() {
        RingBuffer<String> rb = new RingBuffer<>(5);
        assertThrows(IllegalStateException.class, rb::take);
    }

    @Test
    void averageWorksForIntegers() {
        List<Integer> list = List.of(10, 20, 30);
        assertEquals(20.0, GenericUtils.average(list));
    }

    @Test
    void pecsCopyWorks() {
        List<Integer> src = List.of(1, 2, 3);
        List<Number> dest = new ArrayList<>();
        GenericUtils.copy(src, dest);
        assertEquals(3, dest.size());
        assertEquals(1, dest.get(0));
    }
}