class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        if (n == 1) return Arrays.asList(0);

        int[] parent = new int[n];

        int a = bfs(0, adj, parent);

        int b = bfs(a, adj, parent);

        List<Integer> path = new ArrayList<>();

        while (b != -1) {
            path.add(b);
            b = parent[b];
        }

        int size = path.size();

        List<Integer> ans = new ArrayList<>();

        ans.add(path.get(size / 2));

        if (size % 2 == 0) {
            ans.add(path.get(size / 2 - 1));
        }

        return ans;
    }

    private int bfs(int start, List<List<Integer>> adj, int[] parent) {
        int n = adj.size();

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        dist[start] = 0;
        parent[start] = -1;

        int farthest = start;

        while (!q.isEmpty()) {
            int curr = q.poll();

            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    parent[next] = curr;
                    q.add(next);

                    if (dist[next] > dist[farthest]) {
                        farthest = next;
                    }
                }
            }
        }

        return farthest;
    }
}