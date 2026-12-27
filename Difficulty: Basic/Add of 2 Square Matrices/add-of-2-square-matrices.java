class Solution {
    public void addMat(int[][] a, int[][] b) {
        // code here
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                a[i][j]+=b[i][j];
            }
        }
    }
}