class Solution {
    public int search(int[] nums, int target) {
       int low=0;
       int high=nums.length-1;
       while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==target){
            return mid;
        }
        //left half is sorted
        else if(nums[low]<=nums[mid]){
             //is target lies b/w [low..mid]
             if(nums[low]<=target && target<nums[mid]){
                high=mid-1;
             }
             else{
                low=mid+1;
             }
        }
        //right half is sorted
        else{
            //is target lies b/w [mid....high]
             if(nums[mid]<target && target<=nums[high]){
                low=mid+1;
             }
             else{
               high=mid-1;
             }
        }
       }
       return -1;
    }
}          