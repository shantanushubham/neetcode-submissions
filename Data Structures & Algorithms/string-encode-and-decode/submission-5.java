class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int start = 0;
        while (start < str.length()) {
            int[] details = this.getNumber(str, start);
            int lengthOfStr = details[0];
            int lengthOfNumber = details[1];
            int end = start + lengthOfNumber + lengthOfStr + 1;
            list.add(str.substring(start + lengthOfNumber + 1, end));
            start = end;
        }
        return list;
    }

    private int[] getNumber(String str, int start) {
        int index = start;
        int lengthOfStr = 0;
        int number = 0;
        while (Character.isDigit(str.charAt(index))) {
            lengthOfStr++;
            int num = Integer.parseInt(String.valueOf(str.charAt(index)));
            if (lengthOfStr <= 1) {
                number = num;
            } else {
                number = (number * 10) + num;
            }
            index++;
        }
        if (str.charAt(index) == '#') {
            return new int[]{number, lengthOfStr};
        }
        throw new RuntimeException("Wrongly Encoded String");
    }
}
