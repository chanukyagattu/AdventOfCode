package aoc2026.play;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;

public class Day2_Full {

    public static void main(String[] args) {
        String filePath = "src/aoc2026/input/files/day2_ip.txt"; // Replace with your file path

        int currentIndex = 0;
        int totalDistance = 0;

        int[] programFrequency = new int[6]; // 2nd half of the puzzle
        int currentRearrangedIndex = 0;
        long totalRearrangedDistance = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String waypoints = "roygbv";
            String line;

            while ((line = br.readLine()) != null) {
                // 1st half of the puzzle
                for (char ch : line.toCharArray()) {
                    programFrequency[waypoints.indexOf(ch)]++;
                    int nxtIndex = waypoints.indexOf(ch);
                    int distance = (nxtIndex - currentIndex + 6) % 6;

                    if (distance == 0) {
                        distance = 6;
                    }

                    totalDistance += distance;
                    currentIndex = nxtIndex;
                }
            }
        } catch (Exception ignored) {
            System.out.println("2026 day 2 full Exception occurred!!!");
        }

        System.out.println("2026 day 2 first half of this puzzle result.");
        System.out.println("Total distance: " + totalDistance);

        while (true) {
            boolean found = false;

            for (int distance = 6; distance >= 1; distance--) {
                int index = (currentRearrangedIndex + distance) % 6;

                if (programFrequency[index] > 0) {

                    int count = programFrequency[index];

                    totalRearrangedDistance += distance + (long)(count - 1) * 6;

                    programFrequency[index] = 0;
                    currentRearrangedIndex = index;

                    found = true;
                    break;
                }
            }

            if (!found) {
                break;
            }
        }

        System.out.println("2026 day 2 second half of this puzzle result.");
        System.out.println("Total rearranged distance: " + totalRearrangedDistance);

    }

}
