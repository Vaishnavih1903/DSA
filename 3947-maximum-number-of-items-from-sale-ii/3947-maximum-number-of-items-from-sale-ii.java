
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Find maximum factor and minimum price
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Count items having divisible factors
        int[] total = new int[maxFactor + 1];

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i; j <= maxFactor; j += i) {
                total[i] += freq[j];
            }
        }

        // Step 4: Sort items by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long answer = 0;

        // Step 5: Buy beneficial items first
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // No benefit compared to buying normal items
            if (price > 2 * minPrice) {
                break;
            }

            // Number of possible free items
            int gain = total[factor] - 1;

            // Maximum bonus purchases we can afford
            long take = Math.min(gain, remaining / price);

            answer += take * 2;
            remaining -= take * price;
        }

        // Step 6: Spend remaining budget on cheapest item
        answer += remaining / minPrice;

        return (int) answer;
    }
}
