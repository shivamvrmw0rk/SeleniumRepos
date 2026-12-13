package com.framework.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DataProviderUtil {

    public static Object[][] getLoginData() {
        List<Object[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/test/resources/testdata/loginData.csv"))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                data.add(new Object[]{parts[0], parts[1], Boolean.parseBoolean(parts[2])});
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read loginData.csv", e);
        }
        return data.toArray(new Object[0][]);
    }
}