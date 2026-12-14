class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        int n = adj.size();
        
        boolean vist[] = new boolean[n];
        
        dfss(0,adj,vist,ans);
        return ans;
        
    }
    private static void dfss(int curr,ArrayList<ArrayList<Integer>> adj, boolean vist[], ArrayList<Integer> ans){
        
        vist[curr] = true;
        ans.add(curr);
        
      for(int i=0;i<adj.get(curr).size();i++){
          int neigh = adj.get(curr).get(i);
          if(!vist[neigh]){
              dfss(neigh,adj,vist,ans);
          }
      }
    }
}