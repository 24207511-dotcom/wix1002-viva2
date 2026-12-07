/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva2;

/**
 *
 * @author Lenovo
 */

import java.util.Scanner;

public class Question4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int participants, workshops;

        do {
            System.out.print("Enter number of participants: ");
            participants = sc.nextInt();
        } while (participants < 2 || participants > 10);

        do {
            System.out.print("Enter number of workshops: ");
            workshops = sc.nextInt();
        } while (workshops < 2 || workshops > 5);

        int[][] ratings = new int[participants][workshops];

        for (int i = 0; i < participants; i++) {

            System.out.print("Participant " + (i + 1) + " ratings: ");

            for (int j = 0; j < workshops; j++) {

                ratings[i][j] = sc.nextInt();

                while (ratings[i][j] < 1 || ratings[i][j] > 5) {
                    System.out.print("Invalid rating. Enter again: ");
                    ratings[i][j] = sc.nextInt();
                }
            }
        }

        double[] averages = calculateWorkshopAverages(ratings);

        System.out.printf("%-12s %-12s %-15s %s%n",
                "Workshop", "Average", "Positive (%)", "Target");

        for (int j = 0; j < workshops; j++) {

            double percentage = calculatePositivePercentage(ratings, j);

            String target;

            if (percentage >= 75) {
                target = "Achieved";
            } else {
                target = "Not Achieved";
            }

            System.out.printf("%-12d %-12.2f %-15.2f %s%n",
                    j + 1, averages[j], percentage, target);
        }

        System.out.println("Best workshop: Workshop "
                + (findBestWorkshop(averages) + 1));

        System.out.println("Most satisfied participant: Participant "
                + (findMostSatisfiedParticipant(ratings) + 1));

        sc.close();
    }

    public static double[] calculateWorkshopAverages(int[][] ratings) {

        int participants = ratings.length;
        int workshops = ratings[0].length;

        double[] averages = new double[workshops];

        for (int j = 0; j < workshops; j++) {

            int sum = 0;

            for (int i = 0; i < participants; i++) {
                sum += ratings[i][j];
            }

            averages[j] = (double) sum / participants;
        }

        return averages;
    }

    public static double calculatePositivePercentage(
            int[][] ratings, int workshopIndex) {

        int count = 0;

        for (int i = 0; i < ratings.length; i++) {

            if (ratings[i][workshopIndex] >= 4) {
                count++;
            }
        }

        return (double) count / ratings.length * 100;
    }

    public static int findBestWorkshop(double[] averages) {

        int best = 0;

        for (int i = 1; i < averages.length; i++) {

            if (averages[i] > averages[best]) {
                best = i;
            }
        }

        return best;
    }

    public static int findMostSatisfiedParticipant(int[][] ratings) {

        int best = 0;
        double highestAverage = 0;

        for (int i = 0; i < ratings.length; i++) {

            int sum = 0;

            for (int j = 0; j < ratings[i].length; j++) {
                sum += ratings[i][j];
            }

            double average = (double) sum / ratings[i].length;

            if (average > highestAverage) {
                highestAverage = average;
                best = i;
            }
        }

        return best;
    }
}


