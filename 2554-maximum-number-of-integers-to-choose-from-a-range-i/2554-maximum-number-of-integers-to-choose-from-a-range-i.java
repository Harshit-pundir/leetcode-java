class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        int count = 0;

        HashSet<Integer> set = new HashSet<>();
        int sum = 0;
        for(int num : banned) set.add(num);

        for(int i = 1; i <=n; i++){
            if(sum + i <= maxSum && !set.contains(i)){
                sum += i;
                count++;
            }
            if(sum > maxSum) break;
        }
        return count;
    }
}