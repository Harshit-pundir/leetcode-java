class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] p : mappings) {
            if (!map.containsKey(p[0])) {
                map.put(p[0], new HashSet<>());
            }

            map.get(p[0]).add(p[1]);
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {
            int j;
            for (j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a == b) {
                    continue;
                }

                if (!map.containsKey(a) || !map.get(a).contains(b)) {
                    break;
                }
            }

            if (j == sub.length()) {
                return true;
            }
        }

        return false;
    }
}
