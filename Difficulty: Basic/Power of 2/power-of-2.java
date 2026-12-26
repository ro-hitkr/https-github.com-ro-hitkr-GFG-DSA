class Solution {
    public boolean isPowerofTwo(int n) {
        // code here
        return n > 0 && (n & (n-1)) == 0 ? true : false;
       
    }
}