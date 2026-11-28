import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;

        // 1. Find the cheapest item price and maximum factor value
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // 2. Count occurrences of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // 3. Harmonic sieve: accumulate counts of all multiples for each factor
        int[] multiplesCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= maxFactor; m += f) {
                multiplesCount[f] += freq[m];
            }
        }

        // 4. Sort items by price ascending to buy the cheapest bonus-yielding items first
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long totalItems = 0;
        long remBudget = budget;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];

            // Buying 2 copies of the cheapest item gives 2 items for (2 * minPrice).
            // Stop using bonus buys once an item's price reaches or exceeds 2 * minPrice.
            if (price >= 2L * minPrice || remBudget < price) {
                break;
            }

            // Exclude the item itself (i != j) from its valid free-item targets
            long maxBonusCopies = multiplesCount[factor] - 1;
            if (maxBonusCopies <= 0) {
                continue;
            }

            long canBuy = Math.min(maxBonusCopies, remBudget / price);
            totalItems += canBuy * 2;
            remBudget -= canBuy * price;
        }

        // 5. Spend any remaining budget on copies of the cheapest item (+1 item each)
        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}