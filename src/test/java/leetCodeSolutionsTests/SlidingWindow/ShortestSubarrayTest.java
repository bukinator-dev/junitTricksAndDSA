package leetCodeSolutionsTests.SlidingWindow;

import org.junit.jupiter.api.Test;

/**
 * Средняя
 * Кратчайший подмассив с суммой не меньше target
 * Скользящее окно
 * Что берём из прошлой задачи
 * Из средних берём текущую сумму окна, из акций — левую границу, которая двигается по условию.
 * Что здесь нового и почему
 * Здесь шаблон переменного окна в чистом виде: расширяем справа, пока не хватает, сжимаем слева, пока хватает. Работает только потому, что числа положительные и сумма монотонна по длине окна.
 * Дан массив положительных чисел nums и число target. Найдите минимальную длину непрерывного подмассива с суммой ≥ target. Если такого нет, верните 0.
 *
 * Примеры
 * target = 7, nums = [2,3,1,2,4,3] → 2  ([4,3])
 * target = 11, nums = [1,1,1,1,1,1,1,1] → 0
 */
public class ShortestSubarrayTest {
    static int getShortest(int[] nums, int target){ //using sliding window
        int minLength=Integer.MAX_VALUE;
        int left=0;
        int right =0;
        int currentSum=0;
        while(right< nums.length){
            currentSum += nums[right];
            while(currentSum >= target){
                int len = right - left + 1;
                minLength = Math.min(minLength, len);
                currentSum -= nums[left];
                left++;
            }
            right++;
        }
        return minLength;
    }

    static int getMinLengthO2(int[] nums, int target){
        int minLen=Integer.MAX_VALUE;
        int currentsum=0;

        for(int left=0; left< nums.length; left++){
            currentsum =0;
            for(int right=left; right< nums.length; right++){
                currentsum += nums[right];
                if(currentsum >= target){
                    minLen = Math.min(right-left+1,minLen);
                }
            }
        }
        return minLen;
    }

    @Test
    void checkSolution(){
        //this is sliding window without returning back to left pointer.
        System.out.println(getShortest(new int[]{2, 3, 1, 2, 4, 3}, 7));
        //this is o2 solution with two pointer approach
        System.out.println(getMinLengthO2(new int[]{2, 3, 1, 2, 4, 3}, 7));
    }
}

class LongestStringBysubstition{
/**
 * Средняя
 * Самая длинная строка из одной буквы с k заменами
 * Скользящее окно
 * Что берём из прошлой задачи
 * Шаблон «расширить справа, сжать слева» из прошлой задачи переносится один в один.
 * Что здесь нового и почему
 * Меняется агрегат: вместо суммы — массив частот, а условие окна — «длина − частота самой частой буквы ≤ k». Учимся формулировать условие окна для строк.
 * Дана строка s из заглавных латинских букв и число k. Можно заменить не более k символов на любые буквы. Верните длину самой длинной подстроки, состоящей из одинаковых букв после замен.
 *
 * Примеры
 * s = "ABAB", k = 2 → 4
 * s = "AABABBA", k = 1 → 4  ("AABA" → "AAAA")
  */
}