class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        int n = adj.size();
        boolean vis[] = new boolean[n];
        dfss(0,adj,vis,ans);
        return ans;
    }
    private static void dfss(int curr,ArrayList<ArrayList<Integer>> adj,boolean vis[],
List<Integer> ans){
        vis[curr] = true;
        
        ans.add(curr);
        
        for(int i=0;i<adj.get(curr).size();i++){
            int neigh = adj.get(curr).get(i);
            if(!vis[neigh]){
                dfss(neigh,adj,vis,ans);
            }
        }
        
    }
}