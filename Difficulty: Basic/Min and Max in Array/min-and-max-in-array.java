class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int n=arr.length;
        Arrays.sort(arr);
       ArrayList<Integer> ar = new ArrayList<>();
       ar.add(arr[0]);
       ar.add(arr[n-1]);
       return ar;
    }
}
