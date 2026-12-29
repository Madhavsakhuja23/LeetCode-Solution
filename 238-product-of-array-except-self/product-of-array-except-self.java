class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int zeros = 0;
        int indx = -1;
        int prod = 1;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                zeros++;
                indx=i;
            }else{
                prod*=nums[i];
            }
        }
        int res[] = new int[n];
        Arrays.fill(res,0);
        if(zeros==0){
            for(int i=0;i<n;i++){
                res[i]=prod/nums[i];
            }
        }else if(zeros==1){
            res[indx]=prod;
        }
        return res;
    }
}