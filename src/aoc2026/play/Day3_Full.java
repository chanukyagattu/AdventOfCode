package aoc2026.play;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day3_Full {

    public static void main(String[] args) {
        String filePath = "src/aoc2026/input/files/day3_ip.txt"; // Replace with your file path
        char[][] grid = new char[141][141];

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int i = 0;
            while ((line = br.readLine()) != null && i < grid.length) {
                char[] row = line.toCharArray();
                for (int j = 0; j < row.length; j++) {
                    grid[i][j] = row[j];
                }
                i++;
            }
        } catch (Exception ignored) {
            System.out.println("2026 day 3 full Exception occurred!!!");
        }

        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '#') {
                    int tempI = i + 1, tempJ = j + 1;
                    while (tempI < grid.length && tempJ < grid[tempI].length) {
                        if (grid[i][tempJ] == '#' && grid[tempI][j] == '#' && grid[tempI][tempJ] == '#') {
                            count++;
                        }

                        tempI++;
                        tempJ++;
                    }
                }
            }
        }

        System.out.println("2026 day 3 first half of this puzzle result.");
        System.out.println("Total no of Squares: " + count);

        int rows = grid.length, cols = grid[0].length;
        long shiftedSquareCounter = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!tree(grid, r, c)) continue;
                for (int a = 1; c + a < cols; a++) {
                    for (int b = 0; r + a + b < rows && c - b >= 0; b++) {
                        if (tree(grid, r + b, c + a)
                                && tree(grid, r + a + b, c + a - b)
                                && tree(grid, r + a, c - b)) {
                            shiftedSquareCounter++;
                        }
                    }
                }
            }
        }

        System.out.println("2026 day 3 second half of this puzzle result2.");
        System.out.println("Product of 3 least common IDs: " + shiftedSquareCounter);
    }

    static boolean tree(char[][] grid, int r, int c) {
        return grid[r][c] == '#';
    }
}
