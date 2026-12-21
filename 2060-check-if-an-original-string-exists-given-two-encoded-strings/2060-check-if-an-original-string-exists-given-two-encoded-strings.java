
import java.util.*;

class Solution {
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Parse numbers from s1
        int num = 0;

        for (int k = i;
             k < s1.length() && k < i + 3;
             k++) {

            char ch = s1.charAt(k);

            if (!Character.isDigit(ch)) {
                break;
            }

            num = num * 10 + (ch - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Parse numbers from s2
        num = 0;

        for (int k = j;
             k < s2.length() && k < j + 3;
             k++) {

            char ch = s2.charAt(k);

            if (!Character.isDigit(ch)) {
                break;
            }

            num = num * 10 + (ch - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // If s1 has extra unmatched characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // If s2 has extra unmatched characters
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both characters must match
        else if (diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
