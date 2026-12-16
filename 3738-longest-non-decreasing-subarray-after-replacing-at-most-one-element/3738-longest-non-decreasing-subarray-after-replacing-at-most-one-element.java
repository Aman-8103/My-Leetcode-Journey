class Solution {
    public int longestSubarray(int[] vals) {
        int len = vals.length;
        if (len <= 2) {
            return len;
        }

        int[] pref = new int[len];
        int[] suff = new int[len];
        pref[0] = 1;
        suff[len - 1] = 1;

        for (int idx = 1; idx < len; idx++) {
            pref[idx] = (vals[idx - 1] <= vals[idx]) ? pref[idx - 1] + 1 : 1;
        }

        for (int idx = len - 2; idx >= 0; idx--) {
            suff[idx] = (vals[idx] <= vals[idx + 1]) ? suff[idx + 1] + 1 : 1;
        }

        int best = Math.max(1 + suff[1], pref[len - 2] + 1);
        for (int idx = 1; idx < len - 1; idx++) {
            best = Math.max(best, Math.max(pref[idx - 1] + 1, suff[idx + 1] + 1));
            if (vals[idx - 1] <= vals[idx + 1]) {
                best = Math.max(best, pref[idx - 1] + 1 + suff[idx + 1]);
            }
        }

        return best;
    }
}
