import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long total = 0;
        long current = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            current += i - lastSeen[c];
            total += current;
            lastSeen[c] = i;
        }

        return total;
    }
}
