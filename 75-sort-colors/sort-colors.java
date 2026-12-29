class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int low =0;
        int mid = 0;
        int high = n-1;
        while(mid<=high){
            if(nums[mid]==0){
                int tmp = nums[low];
                nums[low]=nums[mid];
                nums[mid]=tmp;
                low++;
                mid++;
            }else if(nums[mid]==2){
                int tmp = nums[high];
                nums[high]=nums[mid];
                nums[mid]=tmp;
                high--;
            }else{
                mid++;
            }
        }
    }
}