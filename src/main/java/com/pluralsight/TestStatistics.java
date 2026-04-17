package com.pluralsight;

import.java.util.Arrays;
import java.util.Scanner;

public class TestStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] scores = getScoresFromUser(scanner, 10);

        double average = calculateAverage(scores);
        int high = findHigh(scores);
        int low = findLow(scores);
        double median = calculateMedian(scores);

        System.out.printf("\n---Test Statistics---\n");
        System.out.printf("Average Score: %.2f\n", average);
        System.out.printf("High Score: %d\n", high);
        System.out.printf("Low Score: %d\n", low);
        System.out.printf("Median Score: %.2f\n", median);
        System.out.printf("Difference (average-median): %.2f\n", (average - median));

        scanner.close();
    }

}
