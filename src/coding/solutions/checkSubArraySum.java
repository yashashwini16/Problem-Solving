//523. Continuous Subarray Sum

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> modIndex = new HashMap<>();
        modIndex.put(0, -1);  // mod 0 seen at index -1 (before array starts)

        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = (sum + nums[i]) % k;

            if (modIndex.containsKey(sum)) {
                if (i - modIndex.get(sum) >= 2) return true;  // Length ≥ 2 check
            } else {
                modIndex.put(sum, i);  // Only store FIRST occurrence of this mod
            }
        }
        return false;
    }
}
