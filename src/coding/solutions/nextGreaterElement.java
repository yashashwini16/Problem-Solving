//496. Next Greater Element I

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums1.length;
        Map<Integer,Integer> map=new HashMap<>();
        Deque<Integer> stack=new ArrayDeque<>();
        for(int num:nums2){
        while(!stack.isEmpty() && num>stack.peek()){
            map.put(stack.pop(),num);
        }
        stack.push(num);
        }

        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=map.getOrDefault(nums1[i],-1);
        }
        return ans;
        
    }
}
