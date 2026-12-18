package com.example.auth.auth_app_java.dsa.arrays;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class BestTimeToBuyAndSellStock implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of(
                    "best-time-to-buy-and-sell-stock", 121, "Best Time to Buy and Sell Stock", Difficulty.EASY)
            .topics(Topic.ARRAYS, Topic.DYNAMIC_PROGRAMMING)
            .description("Given daily prices, find the maximum profit from one buy followed by one later sell (0 if no profit is possible).")
            .complexity("O(n)", "O(1)")
            .example(Map.of("prices", List.of(7, 1, 5, 3, 6, 4)), 5)
            .build();

    /** Solution: track the cheapest price so far and the best profit if we sold today. */
    public int maxProfit(int[] prices) {
        int cheapest = Integer.MAX_VALUE;
        int bestProfit = 0;
        for (int price : prices) {
            cheapest = Math.min(cheapest, price);
            bestProfit = Math.max(bestProfit, price - cheapest);
        }
        return bestProfit;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    @Override
    public Object run(Map<String, Object> input) {
        return maxProfit(Inputs.intArray(input, "prices"));
    }
}
