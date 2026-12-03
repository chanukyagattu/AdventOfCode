package aoc2026.play;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3_AI {

    public static void main(String[] args) throws IOException {
        // Sanity-check against the puzzle's examples first
        check(List.of("#####", "#####", "#####", "#####", "#####"), 30);
        check(List.of("#.#.#", ".....", "#.#.#", ".....", "#.#.#"), 5);
        check(List.of("#.###", ".##.#", "##.##", ".#.#.", ".##.#"), 1);

        List<String> grid = Files.readAllLines(Path.of("src/aoc2026/input/files/day3_ip.txt"))
                .stream().filter(s -> !s.isBlank()).toList();
        System.out.println("Total no of squares: " + countSquares(grid));
        System.out.println("Total no of squares using bitsets: " + countSquaresBitset(grid));
    }

    static long countSquares(List<String> grid) {
        int rows = grid.size();
        long count = 0;
        for (int r = 0; r < rows; r++) {
            String top = grid.get(r);
            int cols = top.length();
            for (int c = 0; c < cols; c++) {
                if (top.charAt(c) != '#') continue;
                for (int d = 1; r + d < rows && c + d < cols; d++) {
                    String bottom = grid.get(r + d);
                    if (top.charAt(c + d) == '#'
                            && bottom.charAt(c) == '#'
                            && bottom.charAt(c + d) == '#') {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    static long countSquaresBitset(List<String> grid) {
        BigInteger[] rows = grid.stream()
                .map(s -> new BigInteger(s.replace('#', '1').replace('.', '0'), 2))
                .toArray(BigInteger[]::new);
        long count = 0;
        for (int r = 0; r < rows.length; r++) {
            for (int d = 1; r + d < rows.length; d++) {
                BigInteger common = rows[r].and(rows[r + d]);
                count += common.and(common.shiftRight(d)).bitCount();
            }
        }
        return count;
    }

    static void check(List<String> grid, long expected) {
        long got = countSquares(grid);
        if (got != expected) throw new AssertionError("expected " + expected + ", got " + got);
    }
}