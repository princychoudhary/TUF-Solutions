class Solution {
   
   public int firstOccurence(int[] nums, int target){
    int low = 0;
    int high = nums.length-1;
    int ans = -1;
    while(low<= high){
        int mid = low+(high-low) /2;
        if(target == nums[mid]){
            ans = mid;
            high = mid-1;
        }
      else if (target < nums[mid]) {
    high = mid - 1;
     }
else {
    low = mid + 1;
}
    }
     return ans;
   } 
    public int lastOccurence(int[] nums, int target){
    int low = 0;
    int high = nums.length-1;
    int ans =-1;
    while(low<= high){
        int mid = low+(high-low) /2;
        if(target == nums[mid]){
            ans =mid;
            low = mid+1;
        }
        else if (target < nums[mid]) {
    high = mid - 1;
}
else {
    low = mid + 1;
}
    }
     return ans;
   } 
   public int[] searchRange(int[] nums, int target) {
     int firstValue = firstOccurence(nums, target);
     int lastValue  = lastOccurence(nums, target);
      return  new int[]{firstValue,lastValue};
    }
}