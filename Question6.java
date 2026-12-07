/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva2;

import java.util.Scanner;

public class Question6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter encoded route: ");
        String encoded = sc.nextLine();

        String route = expandRoute(encoded);

        int[] result = simulateRoute(route);

        System.out.println("Expanded route: " + route);

        System.out.println("Total movements: " + route.length());

        System.out.println("Final position: (" + result[0]
                + ", " + result[1] + ")");

        System.out.println("Returns to origin: " + result[2]);

        sc.close();
    }

    public static int findClosingBracket(String encoded, int openIndex) {

        int count = 0;

        for (int i = openIndex; i < encoded.length(); i++) {

            if (encoded.charAt(i) == '[') {
                count++;
            } else if (encoded.charAt(i) == ']') {
                count--;
            }

            if (count == 0) {
                return i;
            }
        }

        return -1;
    }

    public static String expandRoute(String encoded) {

        String route = "";

        int i = 0;

        while (i < encoded.length()) {

            char c = encoded.charAt(i);

            if (c == 'U' || c == 'D' || c == 'L' || c == 'R') {

                route += c;
                i++;

            } else {

                int repeat = c - '0';

                int openIndex = i + 1;

                int closeIndex = findClosingBracket(encoded, openIndex);

                String inside = encoded.substring(openIndex + 1, closeIndex);

                String expanded = expandRoute(inside);

                for (int j = 0; j < repeat; j++) {
                    route += expanded;
                }

                i = closeIndex + 1;
            }
        }

        return route;
    }

    public static int[] simulateRoute(String route) {

        int x = 0;
        int y = 0;
        int returnCount = 0;

        for (int i = 0; i < route.length(); i++) {

            char command = route.charAt(i);

            if (command == 'U') {
                y++;
            } else if (command == 'D') {
                y--;
            } else if (command == 'L') {
                x--;
            } else if (command == 'R') {
                x++;
            }

            if (x == 0 && y == 0) {
                returnCount++;
            }
        }

        return new int[]{x, y, returnCount};
    }
}
