class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
    int n = adj.size();
    boolean vis[] = new boolean[n];
    
    Queue<Integer> q = new LinkedList<>();
    q.add(0);
    vis[0] = true;
    while(!q.isEmpty()){
        int curr = q.remove();
        ans.add(curr);
        for(int i=0;i<adj.get(curr).size();i++){
            int neigh = adj.get(curr).get(i);
            if(!vis[neigh]){
                q.add(neigh);
                vis[neigh] = true;
            }
        }
    }
        return ans;
    }
    
}