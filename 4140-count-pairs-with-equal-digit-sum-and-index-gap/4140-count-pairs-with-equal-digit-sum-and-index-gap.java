class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int temp = 0;
            int num = nums[i];

            while (num != 0) {
                temp += num % 10;
                num /= 10;
            }

            map.putIfAbsent(temp, new ArrayList<>());
            map.get(temp).add(i);
        }

        long count = 0;

        for (int key : map.keySet()) {

            ArrayList<Integer> list = map.get(key);

            for (int i = 0; i < list.size(); i++) {

                int target = list.get(i) - d;

                int low = 0;
                int high = i - 1;
                int ans = -1;

                while (low <= high) {
                    int mid = low + (high - low) / 2;

                    if (list.get(mid) <= target) {
                        ans = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }

                count += ans + 1;
            }
        }

        return count;
    }
}
