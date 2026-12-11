class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int INF = m + 1;
        int[] pre = new int[n + 1];
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pre[i] == INF) { 
                pre[i + 1] = INF; continue; 
            }
            int p = pre[i];
            while (p < m && t.charAt(p) != s.charAt(i)) p++;
            pre[i + 1] = (p < m) ? p + 1 : INF;
        }
        if (pre[n] != INF) return true; 

        int[] suf = new int[n + 1];
        suf[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] == -1) { 
                suf[i] = -1; continue; 
            }
            int p = suf[i + 1] - 1;
            while (p >= 0 && t.charAt(p) != s.charAt(i)) p--;
            suf[i] = p; 
        }

        for (int i = 0; i < n; i++) {
            if (pre[i] != INF && suf[i + 1] != -1 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}