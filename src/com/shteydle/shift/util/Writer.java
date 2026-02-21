package com.shteydle.shift.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Writer {

    private final GetStatistic statistic = new GetStatistic();

    public void writer(List<String> result, List<String> temp) {
        List<Long> integers = new ArrayList<>();
        List<Float> floats = new ArrayList<>();
        List<String> strings = new ArrayList<>();
        String path = temp.get(0);
        String name = temp.get(1);
        boolean flag = Boolean.parseBoolean(temp.get(2));
        boolean statisticsFlag = Boolean.parseBoolean(temp.get(3));
        boolean fullStatisticsFlag = Boolean.parseBoolean(temp.get(4));
        for (String s : result) {
            try {
                Long.parseLong(s);
                integers.add(Long.parseLong(s));
            } catch (NumberFormatException l) {
                try {
                    Float.parseFloat(s);
                    floats.add(Float.parseFloat(s));
                } catch (NumberFormatException a) {
                    strings.add(s);
                }
            }
        }

        File a = new File(path);
        if (!path.isEmpty()) {
            a.mkdirs();
        }

        if (statisticsFlag) {
            System.out.println("За сеанс было записано: ");
        }
        if (!integers.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(a, name + "integer.txt"), flag))) {
                for (int i = 0; i < integers.size(); i++) {
                    writer.write(integers.get(i) + "\n");
                }
                if (statisticsFlag) {
                    System.out.println("Integers: ");
                    System.out.println("Всего элементов: " + integers.size());
                }
                if (fullStatisticsFlag) {
                    System.out.println(statistic.getIntStatistics(integers));
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        if (!floats.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(a, name + "floats.txt"), flag))) {
                for (int i = 0; i < floats.size(); i++) {
                    writer.write(floats.get(i) + "\n");
                }
                if (statisticsFlag) {
                    System.out.println("Floats: ");
                    System.out.println("Всего элементов: " + floats.size());
                }
                if (fullStatisticsFlag) {
                    System.out.println(statistic.getFloatStatistics(floats));
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        if (!strings.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(a, name + "strings.txt"), flag))) {
                for (int i = 0; i < strings.size(); i++) {
                    writer.write(strings.get(i) + "\n");
                }
                if (statisticsFlag) {
                    System.out.println("Strings: ");
                    System.out.println("Всего элементов: " + strings.size());
                }
                if (fullStatisticsFlag) {
                    System.out.println(statistic.getStringStatistics(strings));
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        if (integers.isEmpty() && floats.isEmpty() && strings.isEmpty()) {
            System.out.println("Не было данных для записи!");
        }
    }
}
