class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<HeightRecord> stack = new Stack<>();
        int maxAreaSoFar = 0;
        for (int i = 0; i < n; i++) {
            if (stack.isEmpty()) {
                stack.push(new HeightRecord(i, heights[i]));
            } else {
                if (heights[i] < stack.peek().height()) {
                    int index = stack.peek().index();
                    while (!stack.isEmpty() && heights[i] < stack.peek().height()) {
                        HeightRecord r = stack.peek();
                        index = r.index();
                        int area = (i - r.index()) * r.height();
                        maxAreaSoFar = Math.max(maxAreaSoFar, area);
                        stack.pop();
                    }
                    stack.push(new HeightRecord(index, heights[i]));
                } else {
                    stack.push(new HeightRecord(i, heights[i]));
                }
            }
        }

        while (!stack.isEmpty()) {
            HeightRecord r = stack.pop();
            int area = (n - r.index()) * r.height();
            maxAreaSoFar = Math.max(area, maxAreaSoFar);
        }
        return maxAreaSoFar;
    }
}

record HeightRecord(int index, int height) {
}
