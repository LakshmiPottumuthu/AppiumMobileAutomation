package com.rl.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

public class FileUtils {
    public static Map<String, String> readValuesFromFile(String filePath) {
        Map<String, String> fieldValues = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Check if the line contains a colon (:) to split it
                if (line.contains(":")) {
                    String[] parts = line.split(":", 2);  // Split at the first occurrence of ":"
                    if (parts.length == 2) {
                        String fieldName = parts[0].trim();
                        String fieldValue = parts[1].trim();
                        fieldValues.put(fieldName, fieldValue);
                    }
                } else {
                    // Handle cases where the line does not contain ":"
                    System.out.println("Warning: Line skipped (no colon found) -> " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file was not found at the specified path: " + filePath);
        } catch (IOException e) {
            System.err.println("Error: An I/O error occurred while reading the file.");
        }

        return fieldValues;
    }
}