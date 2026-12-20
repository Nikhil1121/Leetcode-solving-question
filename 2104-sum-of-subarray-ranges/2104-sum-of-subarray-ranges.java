
class Solution {
    public long subArrayRanges(int[] nums) {

        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    private long sumSubarrayMax(int[] nums) {

        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;

        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                  (i == n || nums[stack[top]] < nums[i])) {

                int mid = stack[top--];

                int left = (top >= 0) ? stack[top] : -1;
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }

    private long sumSubarrayMin(int[] nums) {

        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;

        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                  (i == n || nums[stack[top]] > nums[i])) {

                int mid = stack[top--];

                int left = (top >= 0) ? stack[top] : -1;
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }
}
