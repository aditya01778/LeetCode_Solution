class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        // pre[i]: chars of t consumed to match s[0..i-1] greedily (m+1 = impossible)
        int[] pre = new int[n + 1];
        int p = 0;
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pre[i] > m) { pre[i + 1] = m + 1; continue; }
            while (p < m && t.charAt(p) != s.charAt(i)) p++;
            if (p == m) {
                pre[i + 1] = m + 1;
            } else {
                p++;
                pre[i + 1] = p;
            }
        }

        // No replacement needed
        if (pre[n] <= m) return true;

        // suf[i]: latest start index in t so that s[i..n-1] is a subsequence of t[suf[i]..] (-1 = impossible)
        int[] suf = new int[n + 1];
        suf[n] = m;
        int q = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] == -1) { suf[i] = -1; continue; }
            q = suf[i + 1] - 1;
            while (q >= 0 && t.charAt(q) != s.charAt(i)) q--;
            suf[i] = q; // -1 if not found
        }

        // Try replacing each index i
        for (int i = 0; i < n; i++) {
            if (pre[i] <= m && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}