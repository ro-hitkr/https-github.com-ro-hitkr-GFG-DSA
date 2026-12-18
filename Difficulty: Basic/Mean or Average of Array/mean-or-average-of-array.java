class Solution {
    public static int findMean(int[] arr) {
        // code here
        int mean = 0;
        int n = arr.length;
        int avg = 0;
        for(int i=0;i<arr.length;i++){
            mean +=arr[i];
            avg = (int)Math.floor(mean/n);
        }
        return avg;
    }
};