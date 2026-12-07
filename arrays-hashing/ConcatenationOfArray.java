/*
 * Problem:    Concatenation of Array (Easy)
 * Link:       https://neetcode.io/problems/concatenation-of-array/question?list=neetcode250
 * Node:       Arrays & Hashing
 *
 * Pattern:    Index mapping
 * Idea:       nums[i] lands in two places in the output: ans[i] and ans[i + n].
 *             Loop over the INPUT (n elements) and write both spots each time.
 * Time:       O(n)
 * Space:      O(n) for the output, O(1) extra
 *
 * Mistake I made: looped i up to 2 * n while reading nums[i], which only has
 *                 n elements, so it crashes with ArrayIndexOutOfBoundsException.
 *                 Check the loop bound against the array you are READING from.
 *
 * Another way:    for i in 0..2n-1: ans[i] = nums[i % n]   (the % wraps the index)
 */

import java.util.*;

public class ConcatenationOfArray {

    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        ConcatenationOfArray s = new ConcatenationOfArray();
        System.out.println(Arrays.toString(s.getConcatenation(new int[]{1, 4, 1})));     // [1, 4, 1, 1, 4, 1]
        System.out.println(Arrays.toString(s.getConcatenation(new int[]{22, 21, 20, 1}))); // [22, 21, 20, 1, 22, 21, 20, 1]
        System.out.println(Arrays.toString(s.getConcatenation(new int[]{}))); // []
    }
}
