class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        long min_avg = Integer.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < n; i++){
            long right = 0;

            if(i != n-1){
                right = (prefix[n-1] - prefix[i]) / (n-i-1);
            }

            long diff = Math.abs((prefix[i]/(i+1)) - right);

            if(diff < min_avg){
                min_avg = diff;
                ans = i;
            }
        }

        return ans;
    }
}