class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Integer> l1 = new ArrayList<>();
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    l1.add(i);
                    l1.add(j);
                    return l1.stream().mapToInt(k->k).toArray();
                }
            }
        }
         return l1.stream().mapToInt(k->k).toArray();
    }
}
