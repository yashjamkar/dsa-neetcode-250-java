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
        System.out.println(Arrays.toString(s.getConcatenation(new int[] { 1, 4, 1 }))); // [1, 4, 1, 1, 4, 1]
        System.out.println(Arrays.toString(s.getConcatenation(new int[] { 22, 21, 20, 1 }))); // [22, 21, 20, 1, 22, 21,
                                                                                              // 20, 1]
        System.out.println(Arrays.toString(s.getConcatenation(new int[] {}))); // []
    }
}
