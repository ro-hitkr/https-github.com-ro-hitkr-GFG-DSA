class Solution {
    public int sortedCount(int[][] mat) {
        int row = mat.length;
        int col = mat[0].length;
        int count = 0;
        for(int i=0;i<mat.length;i++){
        boolean inc = true;
        boolean dec = true;
            for(int j=0;j<mat[i].length-1;j++){
              if(mat[i][j]>=mat[i][j+1]){
                  inc = false;
              }
              if(mat[i][j]<=mat[i][j+1]){
                  dec = false;
              }
              if(!inc && !dec){
                  break;
              }
            }
            if(inc || dec){
                count++;
            }
        }
        return count;
    }
}