package com.batch.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class CsvUtil {
    public static ArrayList<String[]> processCsvInputStream(InputStream inputStream) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
        br.readLine();
        String line;
        ArrayList<String[]> listOfFields = new ArrayList<String[]>();
        while((line = br.readLine()) != null) {
            listOfFields.add(line.split(","));
        }
        return listOfFields;
    }
}
