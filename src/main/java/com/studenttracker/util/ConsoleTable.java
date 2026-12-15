package com.studenttracker.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Utility to format and print attractive ASCII tables to the command-line interface.
 */
public class ConsoleTable {

    private final List<String> headers;
    private final List<List<String>> rows = new ArrayList<>();

    public ConsoleTable(String... headers) {
        this.headers = Arrays.asList(headers);
    }

    public void addRow(String... rowValues) {
        rows.add(Arrays.asList(rowValues));
    }

    public void print() {
        if (headers.isEmpty() && rows.isEmpty()) {
            System.out.println("[Empty Table]");
            return;
        }

        int colCount = headers.size();
        int[] colWidths = new int[colCount];

        for (int i = 0; i < colCount; i++) {
            colWidths[i] = headers.get(i).length();
        }

        for (List<String> row : rows) {
            for (int i = 0; i < colCount && i < row.size(); i++) {
                String val = row.get(i);
                if (val != null && val.length() > colWidths[i]) {
                    colWidths[i] = val.length();
                }
            }
        }

        // Print separator
        printSeparator(colWidths);

        // Print header
        System.out.print("|");
        for (int i = 0; i < colCount; i++) {
            System.out.printf(" %-" + colWidths[i] + "s |", headers.get(i));
        }
        System.out.println();

        // Print separator
        printSeparator(colWidths);

        // Print rows
        if (rows.isEmpty()) {
            System.out.print("|");
            int totalW = 0;
            for (int w : colWidths) totalW += w + 3;
            System.out.printf(" %-" + (totalW - 2) + "s|%n", "No records found.");
        } else {
            for (List<String> row : rows) {
                System.out.print("|");
                for (int i = 0; i < colCount; i++) {
                    String val = (i < row.size() && row.get(i) != null) ? row.get(i) : "";
                    System.out.printf(" %-" + colWidths[i] + "s |", val);
                }
                System.out.println();
            }
        }

        // Print closing separator
        printSeparator(colWidths);
    }

    private void printSeparator(int[] colWidths) {
        System.out.print("+");
        for (int w : colWidths) {
            for (int j = 0; j < w + 2; j++) {
                System.out.print("-");
            }
            System.out.print("+");
        }
        System.out.println();
    }
}
