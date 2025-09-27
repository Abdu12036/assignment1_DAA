package org.example;

import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {
    private final String filename;

    public CSVWriter(String filename) {
        this.filename = filename;
    }

    public void writeHeader(String... headers) throws IOException {
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write(String.join(",", headers) + "\n");
        }
    }

    public void appendRow(String... values) throws IOException {
        try (FileWriter fw = new FileWriter(filename, true)) {
            fw.write(String.join(",", values) + "\n");
        }
    }
}
