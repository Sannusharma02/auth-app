package com.example.auth.auth_app_java.learnigDsa.arrays;

public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices){
        int min = prices[0];
        int profit = 0;
        for (int price : prices) {
            if (price < min) {
                min = price;
            }
            profit = Math.max(profit, price - min);
        }
        return profit;
    }

    void main(){
        int[] prices = {7,1,5,3,6,4,9};
        System.out.println(maxProfit(prices));
    }

}
