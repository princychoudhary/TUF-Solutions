class Solution {          
                        
    private int floor( int[] nums, int x){
        int low = 0; int high = nums.length-1;
    
        int ans = -1;
        while(low<= high){
            int mid = low+(high - low)/ 2;
            if(nums[mid] <= x){
               ans = nums[mid];
               low = mid+1;
            }
             else {
                high = mid-1;
             }
        }
       return ans;
    }
    
    private int ceil( int[] nums, int x){
     int low = 0; int high = nums.length-1;
    
        int ans = -1;
        
        while(low<= high){
            int mid = low+(high - low)/ 2;
            if(nums[mid] >= x){
               ans = nums[mid];
               high = mid -1;
            } 
            else{
                low = mid+1;
            }
        }
        return ans;
    }
    
    public int[] getFloorAndCeil(int[] nums, int x) {
    int floorValue = floor(nums,x);
    int ceilValue = ceil(nums, x);

    return new int[]{floorValue, ceilValue};
    }
}