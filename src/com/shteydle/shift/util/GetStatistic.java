package com.shteydle.shift.util;

import java.util.ArrayList;
import java.util.List;

public class GetStatistic {

    public List<String> getIntStatistics(List<Long> data) {
        List<String> statistic = new ArrayList<>();
        long min = data.getFirst();
        long max = data.getFirst();
        long sum = 0;

        for (int i = 0; i < data.size(); i++) {
            long n = data.get(i);
            if (n < min) {
                min = n;
            } else if (n > max) {
                max = n;
            }
            sum += n;
        }
        statistic.add("Минимальное значение: " + min);
        statistic.add("Максимальное значение: " + max);
        statistic.add("Сумма чисел: " + sum);
        statistic.add("Среднее значение: " + (double) sum / data.size());
        return statistic;
    }

    public List<String> getFloatStatistics(List<Float> data) {
        List<String> statistic = new ArrayList<>();
        float min = data.getFirst();
        float max = data.getFirst();
        float sum = 0;
        for (int i = 0; i < data.size(); i++) {
            float n = data.get(i);
            if (n < min) {
                min = n;
            } else if (n > max) {
                max = n;
            }
            sum += n;
        }
        statistic.add("Минимальное значение: " + min);
        statistic.add("Максимальное значение: " + max);
        statistic.add("Сумма чисел: " + sum);
        statistic.add("Среднее значение: " + sum / data.size());

        return statistic;
    }

    public List<String> getStringStatistics(List<String> data) {
        List<String> statistic = new ArrayList<>();
        String min = data.getFirst();
        int minLength = min.length();
        int maxLength = min.length();
        for (int i = 0; i < data.size(); i++) {
            String str = data.get(i);
            if (minLength > str.length()) {
                minLength = str.length();
            } else if (maxLength < str.length()) {
                maxLength = str.length();
            }
        }
        statistic.add("Длина самой короткой строки: " + minLength);
        statistic.add("Длина самой длиной строки: " + maxLength);
        return statistic;
    }
}
