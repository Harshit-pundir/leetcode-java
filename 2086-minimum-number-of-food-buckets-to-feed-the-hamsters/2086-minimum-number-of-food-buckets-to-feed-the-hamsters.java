class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb = new StringBuilder(hamsters);
        int count = 0;
        int n = hamsters.length();
        if(n == 1 && sb.charAt(0) == 'H') return -1;
        else if(n == 1 && sb.charAt(0) == '.') return 0;
        for(int i = 0; i < n; i++){
            char ch = sb.charAt(i);
            if(ch == '.' || ch == 'C') continue;
            if(i == 0){
                if(sb.charAt(i+1) == 'C') continue;
                if(sb.charAt(i+1) == 'H') return -1;
                else if(sb.charAt(i+1) == '.'){
                    sb.setCharAt(i+1,'C');
                    count++;
                }
            }else if(i == n-1){
                if(sb.charAt(i-1) == 'C') continue;
                if(sb.charAt(i-1) == 'H') return -1;
                else if(sb.charAt(i-1) == '.'){
                    sb.setCharAt(i-1,'C');
                    count++;
                }
            }
            else {
                if(sb.charAt(i-1) == 'C') continue;
                else if(sb.charAt(i+1) == 'C') continue;
                else if(sb.charAt(i+1) == '.') {
                    sb.setCharAt(i+1, 'C');
                    count++;
                }
                else if(sb.charAt(i-1) == '.') {
                    sb.setCharAt(i-1, 'C');
                    count++;
                }
                else return -1;
            }
        }
        return count;
    }
}