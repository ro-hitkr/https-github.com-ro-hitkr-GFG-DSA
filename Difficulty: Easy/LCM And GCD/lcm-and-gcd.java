class Solution {
    public static int[] lcmAndGcd(int a, int b) {
        // code here
        int orga = a;
        int orgb = b;
        while(a>0 && b>0){
            if(a>b){
                a=a%b;
                
            }else{
                b = b%a;
            }
        }
           int gcd = (a==0) ?b:a;
           int lcm = (orga / gcd)*orgb;
        return new int[]{lcm,gcd};    
    
}
}