class Solution {
    public void sortColors(int[] arr) {
        int n = arr.length;
        int lo=0;
        int mid = 0;
        int hi = n-1;
        while(mid<=hi){
            if(arr[mid]==0){
                int tmp = arr[lo];
                arr[lo++]=arr[mid];
                arr[mid++]=tmp;
            }else if(arr[mid]==1){
                mid++;
            }else{
                int tmp = arr[hi];
                arr[hi--]=arr[mid];
                arr[mid]=tmp;
            }
        }
    }
}