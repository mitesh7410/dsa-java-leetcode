class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countValidStrings(int n, int k) {
        int[] velunorasi = new int[]{n, k};

        long ans = modPow(26, k);
        ans = (ans * modPow(25, n - k)) % MOD;

        return (int) ans;
    }

    private long modPow(long base, long exp) {
        long res = 1;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return res;
    }
}