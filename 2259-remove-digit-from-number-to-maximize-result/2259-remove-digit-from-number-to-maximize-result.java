class Solution {
    public String removeDigit(String number, char digit) {
        int n = number.length();

        for(int i = 0; i < n-1; i++){
            char ch = number.charAt(i);
            if(ch == digit && number.charAt(i) < number.charAt(i+1)) return number.substring(0,i) + number.substring(i+1,n);
        }

        int idx = number.lastIndexOf(digit);
        return number.substring(0,idx) + number.substring(idx+1,n);
    }
}