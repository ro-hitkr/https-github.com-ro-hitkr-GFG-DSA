class Solution {
    public boolean pairWiseConsecutive(Stack<Integer> st) {
        // code here
     if(st.size()%2!=0)st.pop();
       while(!st.isEmpty()){
           int a = st.pop();
           int b = st.pop();
           if(Math.abs(a-b)!=1) return false;
       }
       return true;
        
    }
}