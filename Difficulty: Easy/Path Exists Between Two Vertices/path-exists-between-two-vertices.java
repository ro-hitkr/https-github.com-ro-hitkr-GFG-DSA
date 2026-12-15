class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        if (u < 0 || u >= n || v < 0 || v >= n) {
            return false;
        }
        return path(adj, u, v, new boolean[n]);
    }

    private boolean path(ArrayList<ArrayList<Integer>> adj, int u, int v, boolean[] vist) {
        if (u == v) {
            return true;
        }

        vist[u] = true;

        for (int next : adj.get(u)) {
            if (!vist[next] && path(adj, next, v, vist)) {
                return true;
            }
        }

        return false;
    }
}