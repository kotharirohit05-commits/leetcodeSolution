import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        // 1. Count factor frequencies and find the minimum price overall
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // 2. Compute how many items have a factor divisible by f (in O(n log n))
        int[] multiplesCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int multiple = f; multiple <= n; multiple += f) {
                multiplesCount[f] += freq[multiple];
            }
        }

        // 3. Sort items by price ascending to greedily pick the cheapest bonus copies
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));

        long remBudget = budget;
        long bonusItemsCount = 0; // Each bonus copy gives 2 items (1 bought + 1 free)
        
        // Baseline: spend all budget on the cheapest item (1 item per minPrice)
        long maxTotalItems = remBudget / minPrice;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            
            // Number of distinct other items this item can unlock for free
            long maxBonusCopies = multiplesCount[factor] - 1;
            if (maxBonusCopies <= 0) continue;

            // How many of these bonus copies we can afford
            long canBuy = Math.min(maxBonusCopies, remBudget / price);
            if (canBuy == 0) break; // Since items are sorted by price, we can't afford any subsequent ones

            remBudget -= canBuy * price;
            bonusItemsCount += canBuy * 2;

            // Check total items if we spend the rest of the budget on the cheapest item
            long currentTotal = bonusItemsCount + (remBudget / minPrice);
            maxTotalItems = Math.max(maxTotalItems, currentTotal);
        }

        return (int) maxTotalItems;
    }
}
