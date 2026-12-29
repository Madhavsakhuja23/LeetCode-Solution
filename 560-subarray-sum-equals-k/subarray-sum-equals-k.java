class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int currSum = 0;
        int res =0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            currSum+=nums[i];

            if(currSum==k){
                res++;
            }

            if(map.containsKey(currSum-k)){
                res+=map.get(currSum-k);
            }
            map.put(currSum, map.getOrDefault(currSum, 0)+1);
        }
        return res;
    }
}