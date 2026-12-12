class Solution {
    public long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;

        for(int num : nums){
            if(Math.abs(num) > mx){
                mx2 = mx;
                mx = Math.abs(num);
            }else if(Math.abs(num) > mx2){
                mx2 = Math.abs(num);
            }
        }

        return mx * mx2 * 100000L;
    }
}