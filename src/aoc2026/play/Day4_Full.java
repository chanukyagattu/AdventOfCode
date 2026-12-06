package aoc2026.play;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day4_Full {

    public static void main(String[] args) {
        String filePath = "src/aoc2026/input/files/day4_ip.txt";
        long total = 0;
        StringBuilder sb = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                sb.append(line.trim());
                for (int len = 1; len <= line.length(); len++) {
                    if (works(line, len)) {
                        total += len;   // smallest working length for this line
                        break;          // stop here, don't try longer lengths
                    }
                }
            }

            System.out.println("2026 day 4 first half of this puzzle result.");
            System.out.println("Total no of Instructions: " + total);

            String barcode = sb.toString();
        // Puzzle 2: same search as Puzzle 1, on the whole thing
            int answer = barcode.length();
            for (int len = 1; len <= barcode.length(); len++) {
                if (works(barcode, len)) {
                    answer = len;
                    break;
                }
            }

            System.out.println("2026 day 4 second half of this puzzle result2.");
            System.out.println("Total no of Instructions: " + answer);

        } catch (Exception e) {
            System.out.println("2026 day 4 Exception occurred: " + e);
        }
    }

    static boolean works(String s, int len) {
        char[] column = new char[len];          // '\0' means no color seen yet
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '?') continue;            // don't care
            int col = i % len;
            if (column[col] == 0) column[col] = ch;      // first color in this column
            else if (column[col] != ch) return false;    // two different colors
        }
        return true;
    }

}
