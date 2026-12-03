class Solution {
    public String toHex(int num) {

        HashMap<Integer, Character> map = new HashMap<>();
        map.put(10,'a');
        map.put(11,'b');
        map.put(12,'c');
        map.put(13,'d');
        map.put(14,'e');
        map.put(15,'f');

        if(num == 0) return "0";

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < 8; i++) {
            st.push(num & 15);
            num >>>= 4;
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()) {
            int val = st.pop();

            if(map.containsKey(val)) {
                sb.append(map.get(val));
            } else {
                sb.append(val);
            }
        }

        while(sb.length() > 1 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }

        return sb.toString();
    }
}