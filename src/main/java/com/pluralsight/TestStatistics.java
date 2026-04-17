package com.pluralsight;

import java.util.Arrays;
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
public static int[] getScoresFromUser(Scanner scanner, int count) {
    int[] scores = new int[count];

    for (int i = 0; i < count; i++) {
        while (true) {
            System.out.print("Enter score #" + (i + 1) + ": ");

            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();

                if (input >= 0) {
                    scores[i] = input;
                    break;
                } else {
                    System.out.println("Score cannot be negative. try again please.");
                }
            } else {
                    System.out.println("invalid input. Please enter a number.");
                    scanner.next();
                }
            }
        }
        return scores;
    }
    //average
    public static double calculateAverage(int[] scores) {
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.length;
    }
    //High
    public static int findHigh(int[] scores) {
        int high = scores[0];
        for (int score : scores) {
            if (score > high) {
                high = score;
            }
        }
        return high;
    }
    //Low
    public static int findLow(int[] scores) {
        int low = scores[0];

        for (int score : scores) {
            if (score < low) {
                low = score;
            }
        }
        return low;
    }
public static double calculateMedian(int[] scores) {
        int[] sorted = Arrays.copyOf(scores, scores.length);
        Arrays.sort(sorted);

        int middle = sorted.length / 2;

        if (sorted.length % 2 == 0) {
            return (sorted[middle - 1] + sorted[middle]) / 2.0;
        } else {
            return  sorted[middle];
        }
    }
}
