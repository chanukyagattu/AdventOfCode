package aoc2026.play;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class Day1_Full {

    public static void main(String[] args) {
        String filePath = "src/aoc2026/input/files/day1_ip.txt"; // Replace with your file path
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                int value = Integer.parseInt(line);
//                frequencyMap.put(value, frequencyMap.getOrDefault(value, 0) + 1); // same as below
                frequencyMap.merge(value, 1, Integer::sum);
            }

        } catch (Exception ignored) {
            System.out.println("2026 day 1 full Exception occurred!!!");
        }

        long result = frequencyMap.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        System.out.println("2026 day 1 first half of this puzzle result.");
        System.out.println("Product of 3 most common IDs: " + result);

        long result2 = frequencyMap.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        System.out.println("2026 day 1 second half of this puzzle result2.");
        System.out.println("Product of 3 least common IDs: " + result2);
    }

}
