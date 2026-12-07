class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for(int i: nums){
            mpp.put(i, mpp.getOrDefault(i, 0) + 1);
        }
        for(Map.Entry<Integer, Integer> e: mpp.entrySet()){
            if(e.getValue()>1) return true;
        }
        return false;
    }
}