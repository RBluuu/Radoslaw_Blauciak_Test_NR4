package test4.zadanienr3;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MinMaxService {
    public static <T extends Comparable<T>> MinMax<T> getMinAndMax(List<T> elements) {
        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Lista jest pusta.");
        }

        T min = elements.get(0);
        T max = elements.get(0);

        for (T element : elements) {
            if (element == null) {
                throw new IllegalArgumentException("Lista nie moze zawierac null");
            } if (min == null || element.compareTo(min) < 0) {
                min = element;
            } if (max == null || element.compareTo(max) > 0) {
                max = element;
            }
        }
        return new MinMax<>(min, max);
    }
}
