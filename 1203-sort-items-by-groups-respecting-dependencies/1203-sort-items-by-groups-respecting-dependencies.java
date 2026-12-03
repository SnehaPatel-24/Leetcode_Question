class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create item graph and group graph
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Topological sort items
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Store sorted items group-wise
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int item : sortedItems) {
            groupItems[group[item]].add(item);
        }

        // Construct final answer in group order
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {
            result.addAll(groupItems[g]);
        }

        // Convert List to int[]
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    // Kahn's Topological Sort
    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
