package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Запускаем программу");
        logger.log("Просим пользователя ввести входные данные для списка");

        try (Scanner scanner = new Scanner(System.in)) {
            int n = readPositiveInt(scanner, logger, "Введите размер списка: ");
            int m = readPositiveInt(scanner, logger, "Введите верхнюю границу для значений: ");

            logger.log("Создаём и наполняем список");
            List<Integer> list = makeRandomList(n, m);
            System.out.print("Вот случайный список: ");
            printListInline(list);

            logger.log("Просим пользователя ввести входные данные для фильтрации");
            int f = readAnyInt(scanner, logger, "Введите порог для фильтра: ");

            Filter filter = new Filter(f);
            List<Integer> filtered = filter.filterOut(list);

            logger.log("Выводим результат на экран");
            System.out.print("Отфильтрованный список: ");
            printListInline(filtered);
        } catch (Exception e) {
            logger.log("Непредвиденная ошибка: " + e.getMessage());
        } finally {
            Logger.getInstance().log("Завершаем программу");
        }
    }

    private static List<Integer> makeRandomList(int n, int exclusiveUpperBound) {
        Logger logger = Logger.getInstance();
        if (exclusiveUpperBound <= 0) {
            logger.log("Верхняя граница должна быть > 0, получено: " + exclusiveUpperBound);
            throw new IllegalArgumentException("Верхняя граница должна быть > 0");
        }
        Random random = new Random();
        List<Integer> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            list.add(random.nextInt(exclusiveUpperBound));
        }
        return list;
    }

    private static int readPositiveInt(Scanner scanner, Logger logger, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                int val = Integer.parseInt(line.trim());
                if (val <= 0) {
                    logger.log("Введено некорректное значение (<= 0): " + val + ". Повторите ввод.");
                } else {
                    return val;
                }
            } catch (NumberFormatException ex) {
                logger.log("Введено нецелое число: \"" + line + "\". Повторите ввод.");
            }
        }
    }

    private static int readAnyInt(Scanner scanner, Logger logger, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException ex) {
                logger.log("Введено нецелое число: \"" + line + "\". Повторите ввод.");
            }
        }
    }

    private static void printListInline(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i + 1 < list.size()) System.out.print(" ");
        }
        System.out.println();
    }
}