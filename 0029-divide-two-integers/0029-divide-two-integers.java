class Solution {
    public int divide(int dividend, int divisor) {
        // Handle integer overflow
        if (dividend == Integer.MIN_VALUE &&
            divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine sign of answer
        boolean negative = (dividend < 0) ^ (divisor < 0);

        // Convert to long to handle Integer.MIN_VALUE
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long quotient = 0;

        // Repeatedly subtract the largest possible multiple
        while (a >= b) {

            long temp = b;
            long count = 1;

            // Find largest power of 2 multiple of divisor
            while (a >= (temp << 1)) {
                temp <<= 1;
                count <<= 1;
            }

            a -= temp;
            quotient += count;
        }

        // Apply sign
        if (negative) {
            quotient = -quotient;
        }

        return (int) quotient;
    }
}