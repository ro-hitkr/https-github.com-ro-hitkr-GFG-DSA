class Solution {
    static ArrayList<Integer> snakePattern(int matrix[][]) {
        // code here
        ArrayList<Integer> arr = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                    return arr;
                }
        int m = matrix.length;
        int n = matrix[0].length;
      for(int i=0;i<m;i++){
          if(i%2==0){
              for(int j = 0;j<n;j++){
                  arr.add(matrix[i][j]);
              }
          }else{
              for(int j = n-1;j>=0;j--){
                  arr.add(matrix[i][j]);
              }
          }
      }
      return arr;
      
    }
}