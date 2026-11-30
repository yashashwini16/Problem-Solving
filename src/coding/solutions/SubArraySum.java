//560. Subarray Sum Equals K

class Solution {
    public int subarraySum(int[] nums, int k) {
         Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);  // Empty prefix has sum 0 (crucial!)
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - k, 0);  // Found matches!
            prefixCount.merge(sum, 1, Integer::sum);         // Store this prefix
        }
        return count;
        
    }
}
