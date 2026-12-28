class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<TemperatureData> stack = new Stack<>();
        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];
            while (!stack.isEmpty() && stack.peek().temp() < temp) {
                TemperatureData data = stack.pop();
                result[data.index()] = i - data.index();
            }
            stack.push(new TemperatureData(temp, i));
        }
        return result;
    }
}

record TemperatureData(int temp, int index) {
}
