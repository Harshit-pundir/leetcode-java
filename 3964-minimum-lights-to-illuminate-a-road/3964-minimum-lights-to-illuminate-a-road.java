class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        boolean[] bulb = new boolean[n];
        int[] diff = new int[n + 1];

        for(int i = 0; i < n; i++) {
            int val = lights[i];

            if(val != 0) {
                int left = Math.max(0, i - val);
                int right = Math.min(n - 1, i + val);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;

        for(int i = 0; i < n; i++) {
            active += diff[i];
            bulb[i] = active > 0;
        }

        int bulbCount = 0;

        for(int i = 0; i < n; i++) {
            if(!bulb[i]) {
                int pos = Math.min(i + 1, n - 1);

                bulb[pos] = true;

                if(pos - 1 >= 0) {
                    bulb[pos - 1] = true;
                }

                if(pos + 1 < n) {
                    bulb[pos + 1] = true;
                }

                bulbCount++;
            }
        }

        return bulbCount;
    }
}
