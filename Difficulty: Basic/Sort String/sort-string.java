class Solution {
    public String sortString(String s) {
        // code here
    char ch[] = s.toCharArray();
    Arrays.sort(ch);
    s = new String(ch);
    return s;
     
    }
}