class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] count = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                count[l]++;
                if (r + 1 < n) {
                    count[r + 1]--;
                }
            }
        }

        int active = 0;
        int dark = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            active += count[i];
            if (active == 0) {
                dark++;
            } else if (dark > 0) {
                ans += (dark + 2) / 3;
                dark = 0;
            }
        }
        if (dark > 0) {
            ans += (dark + 2) / 3;
        }
        return ans;
    }
}
