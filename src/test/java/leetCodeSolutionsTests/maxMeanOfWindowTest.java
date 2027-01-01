package leetCodeSolutionsTests;

import org.junit.jupiter.api.Test;

import java.util.List;

public class maxMeanOfWindowTest {
    public static double getMaxMean(int[] nums, int kLength){
        int left= 0;
        double mean = 0;
        int currentsum= 0;
        int maxSum= Integer.MIN_VALUE;
        for(int right=0; right < nums.length; right++){
            currentsum += nums[right];
            if(right - left +1 > kLength){
                currentsum -= nums[left];
                left++;
            }

            if(right - left + 1 == kLength){
                maxSum = Math.max(currentsum, maxSum);
                mean = (double) maxSum/kLength;
            }
        }
        return mean;
    }

    //buy stock on one day and sell on another.
    //prices = [7,1,5,3,6,4] → 5
    //prices = [7,6,4,3,1] → 0
    //prices[i] price on i day.
    public static int getMaxProfit(int[] prices){
        int left=0;
        int currentDiff=0;
        for(int right=1; right< prices.length; right++){
            if(prices[right] > prices[left]){
                currentDiff = Math.max(prices[right] - prices[left], currentDiff);
            } else{
                left=right;
            }
        }
        return currentDiff;
    }
    //greedy algorithm if many deals allowed

    static int manyDealsMax(List<Integer> prices){
        int profit = 0;
        for(int i=1; i< prices.size();i++){
            int deal = Math.max(0, prices.get(i) - prices.get(i-1));
            profit += deal;
        }
        return profit;
    }

    @Test
    void chekGreedyProfit(){
        var prices = List.of(1,3,2,5,1,4);
        System.out.println(manyDealsMax(prices));
    }

    @Test
    void checkGetMaxProfitsolution(){
        int[] prices = new int[]{7,1,5,3,6,4};
        System.out.println(getMaxProfit(prices));
    }

    @Test
    void checkSolution(){
        int[] nums = new int[]{1,12,-5,-6,50,3};
        System.out.println(getMaxMean(nums,4));
    }
}
