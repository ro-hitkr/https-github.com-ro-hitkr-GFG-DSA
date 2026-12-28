class Solution {

    public long subarrayRanges(int[] arr) {

        return sumSubarrayMax(arr) - sumSubarrayMin(arr);
    }

    private long sumSubarrayMax(int[] arr) {

        int n = arr.length;
        long sum = 0;

        Stack<Integer> st = new Stack<>();

        int[] left = new int[n];
        int[] right = new int[n];

        // Previous Greater Element
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   arr[st.peek()] <= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Next Greater Element (strictly greater)
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   arr[st.peek()] < arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        // Calculate maximum contribution
        for (int i = 0; i < n; i++) {

            long count = (long) (i - left[i]) *
                         (right[i] - i);

            sum += count * arr[i];
        }

        return sum;
    }

    private long sumSubarrayMin(int[] arr) {

        int n = arr.length;
        long sum = 0;

        Stack<Integer> st = new Stack<>();

        int[] left = new int[n];
        int[] right = new int[n];

        // Previous Smaller Element
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Next Smaller Element (strictly smaller)
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   arr[st.peek()] > arr[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        // Calculate minimum contribution
        for (int i = 0; i < n; i++) {

            long count = (long) (i - left[i]) *
                         (right[i] - i);

            sum += count * arr[i];
        }

        return sum;
    }
}