class Solution {
    public int kthElement(int a[], int b[], int k) {
        // code here
       int[] arr = new int[a.length+b.length];
       int i=0,j=0,kk=0;
       
       while(i<a.length && j<b.length){
           if(a[i]<=b[j]){
               arr[kk++] = a[i++];
           }else{
               arr[kk++] = b[j++];
           }
       }
       while(i<a.length){
           arr[kk++] = a[i++];
       }
       while(j<b.length){
           arr[kk++] = b[j++];
       }
       
       return arr[k-1];
    }
}