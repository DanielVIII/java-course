package edu.dvgups.order;

public class RingBuffer<T> {
    private final Object[] buffer;
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public RingBuffer(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Емкость должна быть > 0");
        this.buffer = new Object[capacity];
    }

    public void put(T item) {
        if (size == buffer.length) {
            // Если буфер полон, перезаписываем самый старый элемент
            head = (head + 1) % buffer.length;
            size--;
        }
        buffer[tail] = item;
        tail = (tail + 1) % buffer.length;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T take() {
        if (size == 0) {
            throw new IllegalStateException("Буфер пуст!");
        }
        T item = (T) buffer[head];
        buffer[head] = null;
        head = (head + 1) % buffer.length;
        size--;
        return item;
    }

    public int size() {
        return size;
    }
}