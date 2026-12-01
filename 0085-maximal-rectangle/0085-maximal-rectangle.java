class Solution {
    public int maximalRectangle(char[][] matrix) {
        int maxArea = 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];

        for(int i = 0; i < matrix.length; i++) {

            for(int j = 0; j < cols; j++) {
                if(matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            maxArea = Math.max(maxArea, getMaxArea(heights));
        }

        return maxArea;
    }

    private int getMaxArea(int[] heights) {
        int n = heights.length;

        int[] lse = new int[n];
        int[] rse = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if(st.isEmpty()) {
                lse[i] = -1;
            } else {
                lse[i] = st.peek();
            }

            st.push(i);
        }

        st.clear();
        for(int i = n - 1; i >= 0; i--) {
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if(st.isEmpty()) {
                rse[i] = n;
            } else {
                rse[i] = st.peek();
            }

            st.push(i);
        }

        int maxArea = 0;

        for(int i = 0; i < n; i++) {
            int width = rse[i] - lse[i] - 1;
            int area = heights[i] * width;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
