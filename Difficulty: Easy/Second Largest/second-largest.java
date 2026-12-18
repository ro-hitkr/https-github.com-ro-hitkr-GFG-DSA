class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int first = -1;
        int sec = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>first){
                
                sec = first;
                first = arr[i];
            }else if(arr[i]<first && arr[i]>sec){
                sec = arr[i]; 
            }
        }
        return sec;
    }
}