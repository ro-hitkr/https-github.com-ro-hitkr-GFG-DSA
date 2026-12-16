class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int col[] = new int[adj.size()];
        for(int i=0;i<adj.size();i++){
            col[i] = -1;
        }
        
        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0;i<adj.size();i++){
            if(col[i] == -1){
            q.add(i);
            col[i] = 0;
            
            while(!q.isEmpty()){
                int curr = q.remove();
                for(int j = 0;j<adj.get(curr).size();j++){
                    int next = adj.get(curr).get(j);
                    if(col[next]==-1){
                        int nextcol = (col[curr] == 0) ? 1: 0;
                        col[next] = nextcol;
                        q.add(next);
                    }else if(col[next] == col[curr]){
                        return false;
                    }
                }
            }
                
            }
            
            
        }
        return true;
    }
}