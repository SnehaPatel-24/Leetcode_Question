class Solution {
    public boolean even(int num) {
        int digitcount = 0;

        while (num != 0) {
            num = num / 10;
            digitcount++;
        }

        boolean d = digitcount % 2 == 0;
        return d;
    }

    public int findNumbers(int[] nums) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (even(nums[i])) {
                count++;
            }
        }

        return count;
    }
}