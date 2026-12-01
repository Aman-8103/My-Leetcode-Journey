class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        // Tighter search bounds reduce binary search iterations
        long minVal = Math.min(a, Math.min(b, c));
        long left = minVal;
        long right = minVal * n;

        while (left < right) {
            long mid = left + ((right - left) >>> 1);
            
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    // Iterative GCD avoids recursive stack overhead
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}
