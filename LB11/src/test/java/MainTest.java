import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testIsPrime() {
        assertFalse(Task3.isPrime(-5));
        assertFalse(Task3.isPrime(0));
        assertFalse(Task3.isPrime(1));
        assertTrue(Task3.isPrime(2));
        assertTrue(Task3.isPrime(3));
        assertFalse(Task3.isPrime(4));
        assertTrue(Task3.isPrime(17));
        assertFalse(Task3.isPrime(100));
    }

    @Test
    void testCounterSync() {
        Task2.Counter counter = new Task2.Counter(10);
        counter.decrementSync();
        counter.decrementSync();
        assertEquals(8, counter.getValue());
    }

    @Test
    void testCounterUnsafe() {
        Task2.Counter counter = new Task2.Counter(5);
        counter.decrementUnsafe();
        assertEquals(4, counter.getValue());
    }
}