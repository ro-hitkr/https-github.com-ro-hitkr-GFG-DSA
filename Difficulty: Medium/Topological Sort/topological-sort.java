class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean vis[] = new boolean[adj.size()];
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int i=0;i<adj.size();i++){
            if(!vis[i]){
                
                topSortUtil(adj,i,vis,st);
            }
        }
        while (!st.isEmpty()) {
            ans.add(st.pop());
        }
        return ans;
    }
    
    private static void topSortUtil(ArrayList<ArrayList<Integer>> adj, int curr,
    boolean vis[],Stack<Integer> st){
    
    vis[curr] = true;
    for(int i=0;i<adj.get(curr).size();i++){
        int next = adj.get(curr).get(i);
        if(!vis[next]){
            topSortUtil(adj, next, vis, st);
        }
    }
    st.push(curr);
        
    }
}