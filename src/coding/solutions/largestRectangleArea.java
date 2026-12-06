//84. Largest Rectangle in Histogram
class Solution {
    public int largestRectangleArea(int[] heights) {
         int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>(); // Increasing heights (indices)
        int maxArea = 0;
        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                int width = i - leftBoundary - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
        
    }
}
