import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every item with group = -1
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        // Store items belonging to each group
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                int prevGroup = group[prev];
                int currGroup = group[i];

                if (prevGroup == currGroup) {

                    // Dependency within the same group
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Dependency between different groups
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        // Step 1: Topological sort of groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, totalGroups);

        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // Step 2: Topological sort of items within each group
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            Queue<Integer> queue = new LinkedList<>();

            for (int item : groupItems.get(g)) {
                if (itemIndegree[item] == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {

                int curr = queue.poll();

                result[index++] = curr;
                count++;

                for (int next : itemGraph.get(curr)) {

                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            // Cycle detected inside this group
            if (count != groupItems.get(g).size()) {
                return new int[0];
            }
        }

        return result;
    }

    // Kahn's Algorithm for Topological Sorting
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}