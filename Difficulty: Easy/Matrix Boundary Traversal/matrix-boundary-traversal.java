class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        // code here
     
        
        int row = mat.length;
        int col = mat[0].length;
        
        if(row==1 && col == 1){
            ArrayList<Integer> single = new ArrayList<>();
            single.add(mat[0][0]);
            return single;
        }
        int capacity = (row == 1) ? col : (col == 1) ? row : 2 * (row + col) - 4;
                ArrayList<Integer> arr = new ArrayList<>(capacity);
        
        //left to rigth
        for(int j=0;j<col;j++){
            arr.add(mat[0][j]);
        }
        //right top to bottom
        for(int i =1;i<row;i++){
            arr.add(mat[i][col-1]);
        }
        //bottom right to bottom left
        if(row>1){
            for(int j = col-2;j>=0;j--){
                arr.add(mat[row-1][j]);
            }
        }
        //bottom left to up top + 1
            if(col > 1 && row > 2){
                for(int i = row-2; i >=1;i--){
                    arr.add(mat[i][0]);
                }
            }
            
        return arr;
    }
}
