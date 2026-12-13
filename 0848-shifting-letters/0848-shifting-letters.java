class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = shifts.length;
        long[] suffix = new long[n];

        suffix[n-1] = shifts[n-1] % 26;
        for(int i = n-2; i >= 0; i--){
            suffix[i] = (suffix[i+1] + shifts[i]) % 26;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            long num = suffix[i];
            sb.append((char) ((ch - 'a' + num) % 26 + 'a'));
        }
        return sb.toString();
    }
}