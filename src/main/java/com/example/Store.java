package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Store {

    public static void writeNumbers(String line) {
        try {
            tryWriteNumbers(line);
        } catch (IOException e) {
            System.err.println("Hiba a fájl írása közben: " + e.getMessage());
        }
    }

    private static void tryWriteNumbers(String line) throws IOException {
        try (FileWriter fileWriter = new FileWriter("szamok.txt", StandardCharsets.UTF_8, true);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {
            printWriter.println(line);
        }
    }
}

