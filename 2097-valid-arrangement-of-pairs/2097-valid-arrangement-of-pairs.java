import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, Deque<Integer>> g = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>();

        for (int[] p : pairs) {
            g.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (var e : deg.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        int[][] res = new int[n][2];
        int idx = n - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        while (!st.isEmpty()) {
            Deque<Integer> adj = g.get(st.peek());
            if (adj != null && !adj.isEmpty()) {
                st.push(adj.poll());
            } else {
                int v = st.pop();
                if (!st.isEmpty()) {
                    res[idx--] = new int[]{st.peek(), v};
                }
            }
        }

        return res;
    }
}
