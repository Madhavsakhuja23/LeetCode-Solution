class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
        }
        if(sum%2==1){
            return false;
        }
        boolean prev[] = new boolean[sum/2 +1];
        prev[0]=true;
        for(int indx =1;indx<n;indx++){
            boolean curr[] = new boolean[sum/2 +1];
            curr[0]=true;
            for(int target=1;target<=sum/2;target++){
                boolean notTake = prev[target];
                boolean take = false;
                if(nums[indx]<=target){
                    take = prev[target - nums[indx]];
                }
                curr[target]= notTake || take;
            }
            prev = curr;
        }
        return prev[sum/2];
    }
}