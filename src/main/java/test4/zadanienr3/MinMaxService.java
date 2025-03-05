package test4.zadanienr3;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MinMaxService {
    public static <T extends Comparable<T>> MinMax<T> getMinAndMax(List<T> element) {
        if (element == null || element.isEmpty()) {
            throw new IllegalArgumentException("Lista jest pusta.");
        }

        T min = Collections.min(element);
        T max = Collections.max(element);

        return new MinMax<>(min, max);
    }
}
