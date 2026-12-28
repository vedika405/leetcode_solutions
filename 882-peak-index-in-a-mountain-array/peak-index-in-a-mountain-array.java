class Solution {
    public int peakIndexInMountainArray(int[] arr) {
    //     for(int i = 1; i < arr.length-1; i++){
    //         if(arr[i-1]<arr[i]&& arr[i]>arr[i+1]){

    //             return i;
    //         }
    //     }
    //    return -1; 

    int low = 0 ; 
    int high = arr.length-1;

     while(low<high){
        int mid = low+(high-low)/2;

        if(arr[mid]<arr[mid+1]){
            low = mid+1;
        }
       
        else {
            high = mid;
        }
     }
     
       return low;

    }
}