package com.qentelli.MavenDemo.utils;

import java.io.BufferedReader;
import java.io.FileReader;

public class CSVReader {

    public static String[] getCSVData(String filePath) {

        String[] data = null;

        try {

            BufferedReader br = new BufferedReader(new FileReader(filePath));

            br.readLine();

            String line = br.readLine();

            data = line.split(",");

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return data;
    }
}