import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hashset = new HashSet<>();

        for (int num : nums) {
            if (!hashset.add(num)) {
                return true;
            }
        }
        return false;
    }
}