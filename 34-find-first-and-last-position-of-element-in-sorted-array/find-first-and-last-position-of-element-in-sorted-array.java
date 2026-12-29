class Solution {
    public int[] searchRange(int[] nums, int tar) {
        int low = 0;
        int high = nums.length-1;
        int idx= -1;
        

        while(low<=high){
            int mid = (high + low)/2;
            if(nums[mid]==tar){
                idx = mid;
                low = mid+1;

            }
            else if(nums[mid]>tar){
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        low = 0;
        high = nums.length-1;
        int ldx = -1;
        while(low<=high){
            int mid = (high + low)/2;
            if(nums[mid]==tar){
                ldx = mid;
                high = mid-1;

            }
            else if(nums[mid]>tar){
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        
        
       

        int[] arr = new int[2];
        arr[0]= ldx;
        arr[1]= idx;

        return arr;
    }
}