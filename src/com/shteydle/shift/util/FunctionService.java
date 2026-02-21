package com.shteydle.shift.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FunctionService {

    private final Reader reader = new Reader();
    private final Writer writer = new Writer();

    public void readAndWrite(String[] options) {
        List<String> text = reader.read(findPaths(options));
        writer.writer(text, useOptions(options));
    }


    public List<String> findPaths (String[] option) {
        Pattern pattern = Pattern.compile("^[\\w-]+\\.[a-z0-9]+$", Pattern.CASE_INSENSITIVE);
        List<String> paths = new ArrayList<>();

        for (int i = 0; i < option.length; i++) {
            Matcher matcher = pattern.matcher(option[i]);
            if (matcher.matches()) {
                paths.add(option[i]);
            }
        }

        if (paths.isEmpty()) {
            System.out.println("Нет файлов для чтения!");
        }
        return paths;
    }

    public List<String> useOptions(String[] options) {
        List<String> strings = Arrays.asList(options);
        List<String> temp = new ArrayList<>();
        String path = ".";
        String name = "";
        String bool = "false";
        String staticsFlag = "false";
        String fullStaticsFlag = "false";
        try {
            if (strings.contains("-o")) {
                String str = strings.get(strings.indexOf("-o") + 1);
                if (str.charAt(0) == '/') {
                    path = path + strings.get(strings.indexOf("-o") + 1);
                } else {
                    path = str;
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Не указан путь записи файлов, файлы были записаны в папку по умолчанию!");
        }

        try {
            if (strings.contains("-p")) {
                name = "/" + strings.get(strings.indexOf("-p") + 1);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Не указан префикс файлов!");
        }

        if (strings.contains("-a")) {
            bool = "true";
        }

        if (strings.contains("-s") || strings.contains("-f")) {
            staticsFlag = "true";
            if (strings.contains("-f")) {
                fullStaticsFlag = "true";
            }
        }

        temp.add(path);
        temp.add(name);
        temp.add(bool);
        temp.add(staticsFlag);
        temp.add(fullStaticsFlag);

        return temp;
    }

}
