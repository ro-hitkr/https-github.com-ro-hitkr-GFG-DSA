class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> res = new ArrayList<>();
        int[] ng = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            int curr = arr[i];
            while (!st.isEmpty() && st.peek() <= curr) {
                st.pop();
            }
            ng[i] = st.isEmpty() ? -1 : st.peek();
            st.push(curr);
        }

        for (int val : ng) {
            res.add(val);
        }
        return res;
    }
}