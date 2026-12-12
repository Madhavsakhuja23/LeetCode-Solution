class Solution {
    public int findClosestNumber(int[] nums) {
        int indx = 0;
        int res = Math.abs(nums[0]);
        int n = nums.length;
        for(int i=1;i<n;i++){
            if(res > Math.abs(nums[i])){
                res = Math.abs(nums[i]);
                indx = i;
            }
            if(res==Math.abs(nums[i])){
                if(nums[indx]<nums[i]){
                    indx=i;
                }
            }
        }
        return nums[indx];
    }
}