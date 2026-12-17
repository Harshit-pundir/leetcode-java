class Solution {
    private int[] fa1, fa2;
    private int find(int i, int k) {
        if (k == 0) {
            if (i == fa1[i]) return i;
            return fa1[i] = find(fa1[i], k);
        }
        else {
            if (i == fa2[i]) return i;
            return fa2[i] = find(fa2[i], k);
        }
    }
    private void join(int i, int j, int k) {
        i = find(i, k);
        j = find(j, k);
        if (k == 0) {
            if (i <= j) fa1[j] = i;
            else fa1[i] = j;
        }
        else {
            if (i <= j) fa2[i] = j;
            else fa2[j] = i;
        }
    }
    public int longestArithmetic(int[] nums) {
        int n = nums.length, m = n - 1;
        fa1 = new int[m]; fa2 = new int[m];
        for (int i = 0; i < m; i++) {
            fa1[i] = i;
            fa2[i] = i;
        }
        int[] diff = new int[m];
        for (int i = 1; i < n; i++) {
            diff[i - 1] = nums[i] - nums[i - 1];
        }
        for (int i = 0; i < m - 1; i++) {
            if (diff[i] == diff[i + 1]) {
                join(i, i + 1, 0);
                join(i, i + 1, 1);
            }
        }
        int res = 0;

        for (int i = 0; i < m - 1; i++) {
            res = Math.max(res, i - find(i, 0) + 2);

            res = Math.max(res, find(i + 1, 1) - i + 1);

            if ((diff[i] + diff[i + 1]) % 2 == 0) {
                int mid = (diff[i] + diff[i + 1]) / 2;
                int temp = 2;
                if (i - 1 >= 0 && diff[i - 1] == mid) {
                    temp += i - find(i - 1, 0);
                }
                if (i + 2 < m && diff[i + 2] == mid) {
                    temp += find(i + 2, 1) - i - 1;
                }
                res = Math.max(res, temp);
            }
        }
        return res + 1;
    }
}