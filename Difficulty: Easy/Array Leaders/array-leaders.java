class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        
        ArrayList<Integer> ar = new ArrayList<>();
        int n = arr.length;
        if(n==0) return ar;
        int r = arr[n-1];
        ar.add(r);
        for(int i=n-2;i>=0;i--){
            if(arr[i]>=r){
                r = arr[i];
                ar.add(r);
            }
        
            
        }
        Collections.reverse(ar);
        return ar;
    }
}
