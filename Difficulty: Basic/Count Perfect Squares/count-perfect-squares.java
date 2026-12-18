class Solution {
    static int countSquares(int n) {
        if (n <= 1) return 0;
        return (int) Math.sqrt(n-1);
    }
}