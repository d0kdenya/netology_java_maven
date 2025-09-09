package com.example;

import java.util.*;

public class Main {

    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {
        List<Thread> threads = getThreads();

        for (Thread thread : threads) {
            thread.join();
        }

        int mostFreq = Collections.max(sizeToFreq.entrySet(), Map.Entry.comparingByValue()).getKey();
        int mostFreqCount = sizeToFreq.get(mostFreq);

        System.out.println("Самое частое количество повторений " + mostFreq +
                " (встретилось " + mostFreqCount + " раз)");
        System.out.println("Другие размеры:");

        sizeToFreq.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(e -> {
                    if (e.getKey() != mostFreq) {
                        System.out.println("- " + e.getKey() + " (" + e.getValue() + " раз)");
                    }
                });
    }

    private static List<Thread> getThreads() {
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            Thread thread = new Thread(() -> {
                String route = generateRoute("RLRFR", 100);
                int freq = (int) route.chars().filter(ch -> ch == 'R').count();

                synchronized (sizeToFreq) {
                    sizeToFreq.put(freq, sizeToFreq.getOrDefault(freq, 0) + 1);
                }
            });
            threads.add(thread);
            thread.start();
        }
        return threads;
    }

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }
}
