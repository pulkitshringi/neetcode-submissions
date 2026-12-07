class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Integer> l1 = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int first = nums[i];
            int second = target-first;
            if(l1.contains(second)){
                return new int[]{l1.indexOf(second), i};
            }
            l1.add(first);
        }
        return new int[]{-1, -1};
    }
}
