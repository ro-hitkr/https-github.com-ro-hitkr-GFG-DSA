class Solution {
    public ArrayList<Integer> sieve(int n) {
        // code here
       boolean isPrime[] = new boolean[n+1];
       Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        for(int i=2;i*i<=n;i++){
            if(isPrime[i]){
                for(int j = 2;i*j<=n;j++){
                    isPrime[i*j] = false;
                }
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=2;i<=n;i++){
            if(isPrime[i]){
                result.add(i);
            }
        }
        return result;
    }
}