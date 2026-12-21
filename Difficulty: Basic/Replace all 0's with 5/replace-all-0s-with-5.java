class Solution {
    public int convertFive(int n) {
        // code here
      String s = String.valueOf(n).replace('0','5');
        int result = Integer.parseInt(s);
        return result;
    }
}