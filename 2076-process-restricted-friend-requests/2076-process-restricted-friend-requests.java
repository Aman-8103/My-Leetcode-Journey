import java.util.BitSet;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] par = new int[n];
        BitSet[] mem = new BitSet[n];
        BitSet[] bad = new BitSet[n];

        for (int i = 0; i < n; i++) {
            par[i] = i;
            mem[i] = new BitSet(n);
            mem[i].set(i);
            bad[i] = new BitSet(n);
        }

        for (int[] r : restrictions) {
            bad[r[0]].set(r[1]);
            bad[r[1]].set(r[0]);
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(par, requests[i][0]);
            int rootV = find(par, requests[i][1]);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            if (!bad[rootU].intersects(mem[rootV])) {
                par[rootV] = rootU;
                mem[rootU].or(mem[rootV]);
                bad[rootU].or(bad[rootV]);
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int[] par, int x) {
        while (par[x] != x) {
            par[x] = par[par[x]];
            x = par[x];
        }
        return x;
    }
}
