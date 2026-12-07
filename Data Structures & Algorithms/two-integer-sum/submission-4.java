class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int first = nums[i];
            int second = target-first;
            if(mpp.containsKey(second)){
                return new int[]{mpp.get(second), i};
            }
            mpp.put(first, i);
        }
        return new int[]{-1, -1};
    }
}
