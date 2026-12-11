class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n) {
            return false;
        }

        // pre[i] = index in t just after greedily matching s[0..i-1] (n + 1 if impossible)
        int[] pre = new int[m + 1];
        pre[0] = 0;
        for (int i = 0; i < m; i++) {
            int j = pre[i];
            if (j > n) {
                pre[i + 1] = n + 1;
                continue;
            }
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pre[i + 1] = (j < n) ? j + 1 : n + 1;
        }

        // suf[i] = latest start index in t such that s[i..] is a subsequence of t[suf[i]..] (-1 if impossible)
        int[] suf = new int[m + 1];
        suf[m] = n;
        for (int i = m - 1; i >= 0; i--) {
            int j = suf[i + 1] - 1;
            if (suf[i + 1] < 0) {
                suf[i] = -1;
                continue;
            }
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suf[i] = j;
        }

        // Try replacing s[i]: it needs one free slot in t between the prefix and the suffix
        for (int i = 0; i < m; i++) {
            if (pre[i] <= n && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }

        return false;
    }
}