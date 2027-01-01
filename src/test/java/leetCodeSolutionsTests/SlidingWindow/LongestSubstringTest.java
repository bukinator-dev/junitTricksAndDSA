package leetCodeSolutionsTests.SlidingWindow;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringTest {
    //    Longest Substring Without Repeating Characters:
    //          Find the length of the longest substring without repeating characters.

    @Test
    void SumTask() {
        String input = "abbqwerty";
        System.out.println(checkString(input));

        // Function to find the length of the longest substring without repeating characters`

    }
    private int checkString(String input) {
        int length = 1;
        int startIndex = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i=0; i < input.length(); i++) {
            if(map.containsKey(input.charAt(i))){
                startIndex = Math.max(map.get(input.charAt(i))+1, startIndex);
            }
            map.put(input.charAt(i), i);
            var currentLength = i - startIndex + 1;

            length = Math.max(length, currentLength);
        }
        return length;
    }

    //lognest substring wihtout diplicate
    static int getLongestUnique(String str){
        boolean[] isPresent = new boolean[128];
        int left=0;
        int longestUnique = 0;
        for(int right=0; right< str.length(); right++){
            char currentChar = str.charAt(right);
            if(!isPresent[currentChar]){
                longestUnique = Math.max(longestUnique, right - left+1);
            } else {
                left = right;
            }
            isPresent[currentChar] = true;
        }

        return longestUnique;
    }
    //"abcaqwerty"

    @Test
    void check(){
        System.out.println(getLongestUnique("abcaqwerty"));
    }

}






