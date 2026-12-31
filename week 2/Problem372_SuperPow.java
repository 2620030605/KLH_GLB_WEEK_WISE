class Solution {
    int mod = 1337;

    public int superPow(int a, int[] b) {
        int ans = 1;
        a %= mod;
        for (int d : b) {
            ans = (pow(ans, 10) * pow(a, d)) % mod;
        }
        return ans;
    }

    private int pow(int x, int n) {
        int res = 1;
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
