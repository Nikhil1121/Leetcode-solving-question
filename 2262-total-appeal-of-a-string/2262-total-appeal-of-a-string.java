
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];

        // Initially all characters have last index -1
        java.util.Arrays.fill(last, -1);

        long current = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            last[ch] = i;

            ans += current;
        }

        return ans;
    }
}
