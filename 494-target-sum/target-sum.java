class Solution {
    public int findTargetSumWays(int[] arr, int target) {
        int n = arr.length;
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
        }

        // Reject targets outside [-totalSum, totalSum]
        if (Math.abs(target) > totalSum || (totalSum - target) % 2 != 0) {
            return 0;
        }

        int[] prev = new int[totalSum + 1];
        if (arr[0] == 0) {
            prev[0] = 2;
        } else {
            prev[0] = 1;
            if (arr[0] <= totalSum) {
                prev[arr[0]] = 1;
            }
        }

        for (int indx = 1; indx < n; indx++) {
            int[] curr = new int[totalSum + 1];
            for (int sum = 0; sum <= totalSum; sum++) {
                int notTake = prev[sum];
                int take = 0;
                if (arr[indx] <= sum) {
                    take = prev[sum - arr[indx]];
                }
                curr[sum] = take + notTake;
            }
            prev = curr;
        }

        int res = (totalSum - target) / 2;
        return prev[res];
    }
}
