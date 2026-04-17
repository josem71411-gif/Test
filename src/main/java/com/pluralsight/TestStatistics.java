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
    }
}
