package leetCodeSolutionsTests;

import org.junit.jupiter.api.Test;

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
