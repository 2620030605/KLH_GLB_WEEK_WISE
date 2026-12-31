class Solution {
    long mod = 1000000007L;

    public int monkeyMove(int n) {
        long total = pow(2, n);
        return (int) ((total - 2 + mod) % mod);
    }

    private long pow(long x, int n) {
        long res = 1;
        x %= mod;
        while (n > 0) {
            if (n % 2 == 1) {
                res = (res * x) % mod;
            }
            x = (x * x) % mod;
            n /= 2;
        }
        return res;
    }
}
