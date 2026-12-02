class Solution {
    int[] p;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> pair : pairs) {
            p[find(pair.get(0))] = find(pair.get(1));
        }

        // Count character frequencies per connected component
        int[][] counts = new int[n][26];
        char[] chars = s.toCharArray();
        for (int i = 0; i < n; i++) {
            counts[find(i)][chars[i] - 'a']++;
        }

        // Rebuild string greedily from smallest available character ('a' to 'z')
        int[] ptr = new int[n]; // Tracks current char index (0-25) for each root
        for (int i = 0; i < n; i++) {
            int root = find(i);
            while (counts[root][ptr[root]] == 0) {
                ptr[root]++;
            }
            chars[i] = (char) ('a' + ptr[root]);
            counts[root][ptr[root]]--;
        }

        return new String(chars);
    }

    int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }
}
