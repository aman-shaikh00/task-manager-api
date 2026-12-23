package com.aman.taskmanager.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Generic collection utilities — demonstrates generic methods,
 * bounded type parameters, and wildcards (PECS).
 */
public final class CollectionUtils {

    private CollectionUtils() { }

    /**
     * Filter list elements by predicate.
     * T is the element type — inferred at the call site.
     */
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Transform each element — R is the result type, T is input type.
     */
    public static <T, R> List<R> map(List<T> list, Function<T, R> transformer) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(transformer.apply(item));
        }
        return result;
    }

    /**
     * Returns the maximum element — T must be Comparable.
     */
    public static <T extends Comparable<T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("list must not be empty");
        }
        T best = list.get(0);
        for (T item : list) {
            if (item.compareTo(best) > 0) {
                best = item;
            }
        }
        return best;
    }

    /**
     * Sums numbers — T must be a Number.
     */
    public static <T extends Number> double sum(List<T> numbers) {
        double total = 0;
        for (T n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    /**
     * Copies src to dest — classic PECS example.
     * src is Producer (extends) — we read from it.
     * dest is Consumer (super) — we write to it.
     */
    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        for (T item : src) {
            dest.add(item);
        }
    }

    /**
     * Sums any list of numbers — Number is a supertype of Integer, Double, etc.
     * Using ? extends Number lets callers pass List<Integer>, List<Double>, etc.
     */
    public static double sumWildcard(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
