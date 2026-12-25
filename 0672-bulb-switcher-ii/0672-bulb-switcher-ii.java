class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();

        n = Math.min(n, 6);

        for (int i = 0; i < 16; i++) {
            int count = Integer.bitCount(i);

            if (count <= presses && (presses - count) % 2 == 0) {
                StringBuilder lights = new StringBuilder();

                for (int j = 1; j <= n; j++) {
                    boolean on = true;

                    if ((i & 1) != 0) on = !on;
                    if ((i & 2) != 0 && j % 2 == 0) on = !on;
                    if ((i & 4) != 0 && j % 2 == 1) on = !on;
                    if ((i & 8) != 0 && (j - 1) % 3 == 0) on = !on;

                    lights.append(on ? '1' : '0');
                }

                set.add(lights.toString());
            }
        }

        return set.size();
    }
}