package leetCodeSolutionsTests;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrays {

    @Test
    void getLongestSubArrayOfOnes(){
        System.out.println("Hi there!");
        int[] input = new int[]{0,1,1,0,1,1,1};
        System.out.println(getLongest(input));
    }

    @Test
    void getLongestWithZeroOneSubsctition(){
        //{1,0,1,0,1} here one zero can substitute to 1, and count longest subarray
        int[] input = new int[] {1,1,0,1,0,0,0,1,1};
        System.out.println(getLongestWithSubstitution(input));
    }

    @Test
    void getMaxSumOfWindowSizeWithUniqueNumber(){
        // {1,2,3,4,4,1,6}
        // max window size is 4
        // minimal unique numbers 3
        System.out.println(getMaxsumFrlomWindow(new int[]{2,6,7,3,1,7}, 4,3));
    }

    private int getMaxsumFrlomWindow(int[] arr, int windowSize, int uniqueNums){
        Map<Integer,Integer> numberCounter = new HashMap<>();
        int left=0;
        int maxSum=0;
        int currentSum=0;
        for(int right=0; right<arr.length; right++){
            int num = arr[right];
            numberCounter.merge(num,1,Integer::sum);
            currentSum += num;
            //when widnow size get bigger
            if(right-left+1 > windowSize){
                int leftValue = arr[left];
                currentSum -= leftValue;
                //need to check if value was present only once
                if(numberCounter.merge(leftValue,-1,Integer::sum)==0){
                    numberCounter.remove(leftValue);
                }
                left++;
            }
            //when reached the window size, get the max sum that could appear
            if(right - left +1 == windowSize &&
                numberCounter.size()>=uniqueNums){
                maxSum = Math.max(maxSum, currentSum);
            }
        }
        return maxSum;
    }


    private int getLongestWithSubstitution(int[] arr){
        int leftPointer =-1;
        int zeroIndex=-1;
        int rightPointer =0;
        int maxLen=0;
        while(rightPointer< arr.length){
            if(arr[rightPointer]==0){
                 maxLen = Math.max(maxLen,rightPointer-leftPointer);
                 leftPointer = zeroIndex + 1;
                 zeroIndex = rightPointer;
            }
            rightPointer++;
        }
        if(leftPointer==-1) return arr.length;
        return Math.max(maxLen, rightPointer - leftPointer);
    }

    private static int getLongest(int[] arr){
        //as sliding window
        int leftPointer=0;
        int rightPointer=0;
        int currentSize=0;
        int maxSize=0;
        while(rightPointer<arr.length){
            if(arr[rightPointer]==0){
                currentSize = rightPointer - leftPointer;
                maxSize = Math.max(currentSize,maxSize);
                leftPointer = rightPointer + 1;
            }
            rightPointer++;
        }
        return Math.max(maxSize, rightPointer - leftPointer);
    }
}
