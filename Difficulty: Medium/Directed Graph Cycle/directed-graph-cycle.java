class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        if(adj == null || adj.size() == 0){
                   return false;
               }
        boolean vis[]=new boolean[adj.size()];
        boolean stack[] = new boolean[adj.size()];
        
        for(int i=0;i<adj.size();i++){
            if(!vis[i]){
                if(isCycleUtil(adj,i,vis,stack)){
                    return true;
                }
            }
        }
        
    return false;
    }
    private static boolean isCycleUtil(ArrayList<ArrayList<Integer>> adj, int curr,
    boolean vis[], boolean stack[]){
        vis[curr] = true;
        stack[curr] = true;
        
        for(int i=0;i<adj.get(curr).size();i++){
            int next = adj.get(curr).get(i);
            if(stack[next]){
                return true;
            }else if(!vis[next] && isCycleUtil(adj,next,vis,stack)){
                return true;
            }
        }
        stack[curr] = false;
        return false;
    }
    
}