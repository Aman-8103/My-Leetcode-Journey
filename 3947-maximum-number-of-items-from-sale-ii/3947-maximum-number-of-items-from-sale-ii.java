class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int cheapest = Integer.MAX_VALUE;
        int maxFactor = 0;

        // 1. Find the cheapest item price and the maximum factor
        for (int[] item : items) {
            cheapest = Math.min(cheapest, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }

        // 2. Count frequency of each factor and accumulate multiples (Sieve approach)
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int i = 1; i <= maxFactor; i++) {
            if (freq[i] > 0) {
                for (int multiple = 2 * i; multiple <= maxFactor; multiple += i) {
                    freq[i] += freq[multiple];
                }
            }
        }

        // 3. Group profitable 2-for-1 deals (price <= 2 * cheapest) by price
        TreeMap<Long, Long> costCount = new TreeMap<>();
        for (int[] item : items) {
            long cost = item[1];
            // Subtract 1 to exclude the item itself
            long freeCopiesAvailable = freq[item[0]] - 1; 

            if (freeCopiesAvailable > 0 && cost <= 2L * cheapest) {
                costCount.put(cost, costCount.getOrDefault(cost, 0L) + freeCopiesAvailable);
            }
        }

        // 4. Greedily buy the cheapest 2-item deals first, then single cheapest items
        long remBudget = budget;
        long totalItems = 0;

        for (Map.Entry<Long, Long> entry : costCount.entrySet()) {
            long cost = entry.getKey();
            long maxPairs = entry.getValue();

            long pairsToBuy = Math.min(maxPairs, remBudget / cost);
            totalItems += 2 * pairsToBuy;
            remBudget -= pairsToBuy * cost;
        }

        // Spend leftover budget on the cheapest single item
        totalItems += remBudget / cheapest;

        return (int) totalItems;
    }
}
