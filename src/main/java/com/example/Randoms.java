package com.example;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;

public class Randoms implements Iterable<Integer> {
    private final Random random = new Random();
    private final int min;
    private final int max;

    public Randoms(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Минимальное значение не может быть больше максимального: min=" + min + ", max=" + max);
        }
        this.min = min;
        this.max = max;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public Integer next() {
                if (min == max) {
                    return min;
                }
                return random.nextInt((max - min) + 1) + min;
            }
        };
    }
}