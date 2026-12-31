class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean isNeg = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        int res = 0;

        for (int i = 31; i >= 0; i--) {
            if ((a >> i) >= b) {
                res += (1 << i);
                a -= (b << i);
            }
        }

        return isNeg ? -res : res;
    }
}
