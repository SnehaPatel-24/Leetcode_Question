
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate adjacent differences
        long[] diff = new long[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        // Step 2: Precompute left runs
        int m = n - 1;

        int[] left = new int[m];
        int[] right = new int[m];

        left[0] = 1;

        for (int i = 1; i < m; i++) {

            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 3: Precompute right runs
        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {

            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 4: Longest existing arithmetic subarray
        int longest = 1;

        for (int i = 0; i < m; i++) {
            longest = Math.max(longest, left[i] + 1);
        }

        int answer = longest;

        // Replacing an endpoint can extend an existing
        // arithmetic subarray by one element.
        if (longest < n) {
            answer = Math.max(answer, longest + 1);
        }

        // Step 5: Try replacing every interior element
        for (int i = 1; i < n - 1; i++) {

            long numerator =
                (long) nums[i + 1] - nums[i - 1];

            // Required difference must be an integer
            if (numerator % 2 != 0) {
                continue;
            }

            long d = numerator / 2;

            int leftRun = 0;
            int rightRun = 0;

            // Extend left
            int leftIndex = i - 2;

            if (leftIndex >= 0 &&
                diff[leftIndex] == d) {

                leftRun = left[leftIndex];
            }

            // Extend right
            int rightIndex = i + 1;

            if (rightIndex < m &&
                diff[rightIndex] == d) {

                rightRun = right[rightIndex];
            }

            int currentLength =
                leftRun + rightRun + 3;

            answer = Math.max(answer, currentLength);
        }

        return Math.min(answer, n);
    }
}
