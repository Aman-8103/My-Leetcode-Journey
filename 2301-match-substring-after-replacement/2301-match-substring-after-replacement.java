class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];
        for (char[] map : mappings) {
            allowed[map[0]][map[1]] = true;
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && (sArr[i + j] == subArr[j] || allowed[subArr[j]][sArr[i + j]])) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}
