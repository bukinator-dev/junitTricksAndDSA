package leetCodeSolutionsTests;

import org.junit.jupiter.api.Test;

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

    @Test
    void checkSolution(){
        int[] nums = new int[]{1,12,-5,-6,50,3};
        System.out.println(getMaxMean(nums,4));
    }
}
