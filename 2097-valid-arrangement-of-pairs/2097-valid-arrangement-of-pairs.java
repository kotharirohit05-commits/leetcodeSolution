import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> netDeg = new HashMap<>(); // outDegree - inDegree

        // 1. Build graph and track net degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            netDeg.put(u, netDeg.getOrDefault(u, 0) + 1);
            netDeg.put(v, netDeg.getOrDefault(v, 0) - 1);
        }

        // 2. Find start node (netDeg == 1, or default to pairs[0][0])
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netDeg.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Hierholzer's Algorithm populating result directly from back to front
        int[][] result = new int[pairs.length][2];
        int idx = pairs.length - 1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        int prev = -1;

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                int node = stack.pop();
                if (prev != -1) {
                    result[idx][0] = node;
                    result[idx][1] = prev;
                    idx--;
                }
                prev = node;
            }
        }

        return result;
    }
}
