class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
       if(edges.length != V-1){
           return false;
       }
       List<List<Integer>> list = new ArrayList<>();
       for(int i=0;i<V;i++){
           list.add(new ArrayList<>());
       }
       
       for(int edge[]:edges){
           int u = edge[0];
           int v = edge[1];
           if(u==v){
               return false;
           }
           list.get(u).add(v);
           list.get(v).add(u);
       }
       boolean vis[] = new boolean[V];
       Queue<Integer> q = new LinkedList<>();
       vis[0] = true;
       q.offer(0);
       
       int viscount = 1;
       
       while(!q.isEmpty()){
           int curr = q.remove();
           for(int neigh:list.get(curr)){
               if(!vis[neigh]){
                   vis[neigh] = true;
                   viscount++;
                   q.offer(neigh);
               }
           }
       }
       return viscount ==  V;
    }
}