class Solution {
    public String reverseWords(String s) {
        // Code here
        if (s == null || s.isEmpty()) {
                    return s;
                }
        String st[] = s.split("\\.");
        StringBuilder sb = new StringBuilder();
        for(int i=st.length-1;i>=0;i--){
            if(st[i].isEmpty()){
                continue;
            }
            if(sb.length()>0){
                sb.append(".");
            }
            sb.append(st[i]);
        }
        return sb.toString();
    }
}
