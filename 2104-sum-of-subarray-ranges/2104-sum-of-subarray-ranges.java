
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0, sumMin = 0;

        Stack<Integer> st = new Stack<>();

        // Calculate sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                  (i == n || nums[st.peek()] < nums[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                sumMax += (long) nums[mid] *
                          (mid - left) * (right - mid);
            }
            st.push(i);
        }

        st.clear();

        // Calculate sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                  (i == n || nums[st.peek()] > nums[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                sumMin += (long) nums[mid] *
                          (mid - left) * (right - mid);
            }
            st.push(i);
        }

        return sumMax - sumMin;
    }
}
