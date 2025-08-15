package com.example;

import java.util.ArrayList;
import java.util.List;

public class Filter {
    protected final int threshold;

    public Filter(int threshold) {
        this.threshold = threshold;
    }

    public List<Integer> filterOut(List<Integer> source) {
        Logger logger = Logger.getInstance();
        logger.log("Запускаем фильтрацию");

        List<Integer> result = new ArrayList<>();
        int passed = 0;
        int total = source.size();

        for (Integer v : source) {
            if (v >= threshold) {
                logger.log("Элемент \"" + v + "\" проходит");
                result.add(v);
                passed++;
            } else {
                logger.log("Элемент \"" + v + "\" не проходит");
            }
        }

        logger.log("Прошло фильтр " + passed + " " + pluralize(passed, "элемент", "элемента", "элементов")
                + " из " + total);
        return result;
    }

    private static String pluralize(int n, String form1, String form2, String form5) {
        int nAbs = Math.abs(n);
        int d10 = nAbs % 10;
        int d100 = nAbs % 100;
        if (d10 == 1 && d100 != 11) return form1;
        if (d10 >= 2 && d10 <= 4 && (d100 < 12 || d100 > 14)) return form2;
        return form5;
    }
}

