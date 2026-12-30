class Solution {
    public boolean isBalanced(String s) {
        // code here
      
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c == '[' || c == '{' || c == '('){
                st.push(c);
            }else{
                if(st.size() == 0){
                    return false;
                }
                char top = st.peek();
                if(same(c,top)){
                    st.pop();
                }else{
                    return false;
                }
            }
            
        }
        return st.size() == 0;
        
        
            }
            static boolean same(char c, char b){
                if(c == ')' && b == '(') return true;
                if(c == '}' && b == '{') return true;
                if(c == ']' && b == '[') return true;
                return false;
            }
}
