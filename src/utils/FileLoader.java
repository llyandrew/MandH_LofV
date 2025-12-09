// File: utils/FileLoader.java
package utils;

/*
file loader utility to read data files
*/

import java.io.*;
import java.util.*;

public class FileLoader {

    public static List<String[]> loadData(String filePath) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { //skip first line (column names)
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) continue;
                String[] parts = line.trim().split("\\s+");
                data.add(parts);
            }
        } catch (IOException e) {
            System.err.println("Error file: " + filePath);
        }
        return data;
    }
}
