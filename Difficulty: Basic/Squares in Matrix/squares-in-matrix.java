class Solution {
    public int squaresInMatrix(int m, int n) {
        // code here
        int sum = 0;
        while(m>0 && n>0){
            sum+=(m*n);
            m--;
        n--;
            
        }
        return sum;
    
    }
};
