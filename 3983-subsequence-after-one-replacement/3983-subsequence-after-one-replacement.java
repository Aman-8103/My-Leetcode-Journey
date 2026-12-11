class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int noReplace = 0;  // Longest prefix of s matched without any replacement
        int oneReplace = 0; // Longest prefix of s matched using at most 1 replacement

        for (int i = 0; i < m; i++) {
            char c = t.charAt(i);

            // 1. Extend the 1-replacement match if the next character matches naturally
            if (oneReplace < n && c == s.charAt(oneReplace)) {
                oneReplace++;
            }

            // 2. Use the 1 replacement right now at t[i] to advance from the no-replacement state
            if (noReplace + 1 > oneReplace) {
                oneReplace = noReplace + 1;
            }

            // 3. Advance the no-replacement match if t[i] matches s[noReplace]
            if (noReplace < n && c == s.charAt(noReplace)) {
                noReplace++;
            }

            if (oneReplace == n) {
                return true;
            }
        }

        return false;
    }
}
