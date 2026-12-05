class Solution {
    public String resultingString(String s) {
        StringBuilder stack=new StringBuilder();
                for (char ch : s.toCharArray()) {

            int n = stack.length();

            if (n > 0) {
                char top = stack.charAt(n - 1);

                // Check if characters are consecutive
                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}