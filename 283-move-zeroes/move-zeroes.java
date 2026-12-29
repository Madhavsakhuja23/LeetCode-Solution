class Solution {
    public void moveZeroes(int[] arr) {
        int l =0;
        int r =0;
        int n = arr.length;
        while(r<n){
            if(r<n && arr[r]==0){
                r++;
            }else if(arr[l]==0 && r<n && l<n){
                int temp =  arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;
                r++;
            }else{
                l++;
                r++;
            }
        }
    }
}