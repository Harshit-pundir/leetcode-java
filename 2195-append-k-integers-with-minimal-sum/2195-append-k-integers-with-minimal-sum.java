class Solution {
    public long minimalKSum(int[] nums, int k) {
        Arrays.sort(nums);

        long sum = 0;
        long num = 1;

        for(int x : nums) {
            while(num < x && k > 0) {
                sum += num;
                num++;
                k--;
            }

            num = Math.max(num, x + 1);
        }

        while(k > 0) {
            sum += num;
            num++;
            k--;
        }

        return sum;
    }
}