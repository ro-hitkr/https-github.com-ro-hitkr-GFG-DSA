class Solution {
    public int binarySearch(int[] arr, int k) {
        // code here
        int lp = 0;
        int rp = arr.length-1;
        while(lp<=rp){
            int mid = lp+(rp-lp)/2;
            if(arr[mid] == k){
                return mid;
            } if(arr[mid]<k){
                lp = mid+1;
            }else{
                rp=mid-1;
            }
        }
return -1;    }
}