class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        if(adj.size()<0){
            return false;
        }
        boolean vis[]= new boolean[adj.size()];
        for(int i=0;i<adj.size();i++){
            if(!vis[i]){
               if( util(adj,vis,i,-1)){
                   return true;
               }
                
            }
        }
        return false;
    }
    private static boolean util(ArrayList<ArrayList<Integer>> adj, boolean vis[],
    int curr, int par){
        
    vis[curr] = true;
    
    for(int i=0;i<adj.get(curr).size();i++){
        int next = adj.get(curr).get(i);
        
        if(!vis[next]){
            if(util(adj,vis,next,curr)){
                return true;
            }
        }
        else if(vis[next] && next!=par){
            return true;
        }
    }
    return false;
    
    }
}