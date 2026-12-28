class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int index = 0;
        while (index < tokens.length) {
            String currentToken = tokens[index];
            boolean isOperation = false;
            int number = 0;
            try {
                number = Integer.parseInt(currentToken);
            } catch (NumberFormatException e) {
                isOperation = true;
            }
            if (isOperation) {
                char operation = currentToken.charAt(0);
                int right = stack.pop();
                int left = stack.pop();
                int result = 0;
                switch (operation) {
                    case '+' -> result = left + right;
                    case '-' -> result = left - right;
                    case '*' -> result = left * right;
                    case '/' -> result = left / right;
                }
                stack.push(result);
            } else {
                stack.push(number);
            }
            index++;
        }
        return stack.peek();
    }
}
