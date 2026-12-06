package aoc2026.play;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day6_Full {

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/aoc2026/input/files/day6_ip.txt"));
        System.out.println("2026 day 6 first half of this puzzle.");
        findCenter(lines);
    }

    static int findCenter(List<String> lines) {
        // Build connections in both directions
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) continue;
            int dash = line.indexOf('-');
            int a = Integer.parseInt(line.substring(0, dash).trim());
            for (String s : line.substring(dash + 1).split(",")) {
                int b = Integer.parseInt(s.trim());
                adj.computeIfAbsent(a, k -> new HashSet<>()).add(b);
                adj.computeIfAbsent(b, k -> new HashSet<>()).add(a);
            }
        }

        // Flood inward from every border light (fewer than 4 wires)
        Map<Integer, Integer> dist = new HashMap<>();
        Deque<Integer> queue = new ArrayDeque<>();
        for (Map.Entry<Integer, Set<Integer>> e : adj.entrySet()) {
            if (e.getValue().size() < 4) {
                dist.put(e.getKey(), 0);
                queue.add(e.getKey());
            }
        }

        int center = -1;
        while (!queue.isEmpty()) {
            int light = queue.poll();
            center = light;
            for (int next : adj.get(light)) {
                if (!dist.containsKey(next)) {
                    dist.put(next, dist.get(light) + 1);
                    queue.add(next);
                }
            }
        }

        int side = (int) Math.round(Math.sqrt(adj.size()));
        System.out.println("Lights: " + adj.size() + " (side " + side + ")");
        System.out.println("Center: " + center + " (distance " + dist.get(center) + " from the edge)");
        return center;
    }
}