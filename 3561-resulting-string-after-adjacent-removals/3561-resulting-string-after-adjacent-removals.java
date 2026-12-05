
class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for (char ch : s.toCharArray()) {

            if (top >= 0) {
                char prev = stack[top];

                if (Math.abs(ch - prev) == 1 || Math.abs(ch - prev) == 25) {
                    top--;
                    continue;
                }
            }

            stack[++top] = ch;
        }

        return new String(stack, 0, top + 1);
    }
}
