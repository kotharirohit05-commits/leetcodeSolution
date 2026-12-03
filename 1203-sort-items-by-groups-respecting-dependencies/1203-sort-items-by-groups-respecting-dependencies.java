import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign a unique group ID to each ungrouped item (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize adjacency lists and in-degree arrays for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[groupId];

        // 3. Populate graphs based on beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group dependency: group[prev] -> group[curr] (if different groups)
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Topologically sort both groups and items
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupIndegree, groupId);
        List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree, n);

        if (sortedGroups.isEmpty() || sortedItems.isEmpty()) {
            return new int[0];
        }

        // 5. Group the topologically sorted items by their group ID
        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < groupId; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // 6. Build the final array following the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order.size() == totalNodes ? order : new ArrayList<>();
    }
}
