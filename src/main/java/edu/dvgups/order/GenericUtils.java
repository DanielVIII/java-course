package edu.dvgups.order;

import java.util.ArrayList;
import java.util.List;

public class GenericUtils {

    // Утилита: среднее для T extends Number
    public static <T extends Number> double average(List<T> list) {
        if (list == null || list.isEmpty()) return 0.0;
        double sum = 0.0;
        for (T item : list) {
            sum += item.doubleValue();
        }
        return sum / list.size();
    }

    // Метод с wildcard по правилу PECS (Producer Extends, Consumer Super)
    // Копирует элементы из src (откуда берем - extends) в dest (куда кладем - super)
    public static <T> void copy(List<? extends T> src, List<? super T> dest) {
        for (T item : src) {
            dest.add(item);
        }
    }
}