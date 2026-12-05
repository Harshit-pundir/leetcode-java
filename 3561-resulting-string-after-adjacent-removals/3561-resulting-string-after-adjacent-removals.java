class Solution {
    public String resultingString(String s) {
        int n =  s.length();
        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty() && (Math.abs(ch-st.peek()) == 1 || Math.abs(ch-st.peek()) == 25)) st.pop();
            else st.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}