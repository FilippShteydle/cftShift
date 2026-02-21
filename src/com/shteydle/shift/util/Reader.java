package com.shteydle.shift.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Reader {


    public List<String> read(List<String> paths) {
        List<String> temp = new ArrayList<>();
        for (String path : paths) {
            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    temp.add(line);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        return temp;
    }
}
