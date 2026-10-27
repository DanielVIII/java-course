package edu.dvgups.order;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Тест RingBuffer (Кольцевой буфер):");
        RingBuffer<String> buffer = new RingBuffer<>(3);
        buffer.put("Первый");
        buffer.put("Второй");
        buffer.put("Третий");
        System.out.println("Взяли: " + buffer.take());
        buffer.put("Четвертый");
        System.out.println("Взяли: " + buffer.take());
        System.out.println("Взяли: " + buffer.take());

        try {
            buffer.take();
        } catch (IllegalStateException e) {
            System.out.println("Ожидаемая ошибка: " + e.getMessage());
        }

        System.out.println("\nТест Утилиты (Среднее):");
        List<Integer> ints = List.of(10, 20, 30, 40);
        List<Double> doubles = List.of(1.5, 2.5, 3.5);
        System.out.println("Среднее Integer: " + GenericUtils.average(ints));
        System.out.println("Среднее Double: " + GenericUtils.average(doubles));

        System.out.println("\nТест PECS (Копирование):");
        List<Integer> src = List.of(1, 2, 3);
        List<Number> dest = new ArrayList<>();
        GenericUtils.copy(src, dest);
        System.out.println("Скопированный список: " + dest);

        System.out.println("\nТест Pair:");
        Pair<String, Integer> pair = Pair.of("Возраст", 25);
        System.out.println(pair);
    }
}