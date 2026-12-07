class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] arr = new int[nums.length][2];
        for(int i=0;i<nums.length;i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        };
        Arrays.sort(arr, (a, b)-> {
            return a[0] - b[0];
        });
        int i =0;
        int j = arr.length-1;
        while(i<j){
            int sum = arr[i][0]+arr[j][0];
            if(sum==target){
                int[] arr2 = {arr[i][1], arr[j][1]};
                Arrays.sort(arr2);
                return arr2;
            }
            else if(sum>target){
                j--;
            }
            else i++;
        }
        return new int[]{};
    }
}
