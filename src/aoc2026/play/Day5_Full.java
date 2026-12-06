package aoc2026.play;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5_Full {

    public static void main(String[] args) {
        String line = "[/3] [*9] [9] [*7] [bksp] [oct] [0->3] [1->9] [7]";

        List<String> buttons = parseButtons(line);

        System.out.println("2026 day 5 first half of this puzzle.");
        System.out.println("Total SUM: " + sumReachable(buttons, 3, Long.MAX_VALUE));

        System.out.println("2026 day 5 second half of this puzzle.");
        System.out.println("Total SUM: " + sumReachable(buttons, Integer.MAX_VALUE, 9999));
    }

    static List<String> parseButtons(String line) {
        List<String> buttons = new ArrayList<>();
        for (String token : line.trim().split("\\s+")) {
            buttons.add(token.substring(1, token.length() - 1));   // strip the [ ]
        }
        return buttons;
    }

    static long sumReachable(List<String> buttons, int maxPresses, long maxValue) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        Set<Long> current = new HashSet<>(seen);

        // Stop when we hit the press limit OR when a level finds nothing new
        for (int p = 0; p < maxPresses && !current.isEmpty(); p++) {
            Set<Long> next = new HashSet<>();
            for (long value : current) {
                for (String button : buttons) {
                    long result = pressButton(value, button);
                    if (result > maxValue) continue;   // too many digits: the button does nothing
                    if (seen.add(result)) {
                        next.add(result);
                    }
                }
            }
            current = next;
        }

        long sum = 0;
        for (long value : seen) sum += value;
        return sum;
    }

    static long pressButton(long value, String button) {
        if (button.equals("oct"))   return Long.parseLong(Long.toOctalString(value));
        if (button.equals("bksp"))  return value / 10;
        if (button.startsWith("*")) return value * Long.parseLong(button.substring(1));
        if (button.startsWith("/")) return value / Long.parseLong(button.substring(1));
        if (button.contains("->")) {
            String[] parts = button.split("->");
            return Long.parseLong(String.valueOf(value).replace(parts[0], parts[1]));
        }
        return value == 0 ? Long.parseLong(button) : Long.parseLong(value + button);
    }
}