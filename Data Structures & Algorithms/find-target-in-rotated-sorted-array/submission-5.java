class Solution {
    public int search(int[] nums, int target) {
        // for(int i=0;i<nums.length;i++){
        // if(nums[i] == target) return i;
        // } 
        // return -1;


        int l = 0,r = nums.length-1;
        while(l <= r){
            int mid = l + (r - l) / 2;
            if(nums[mid] == target) return mid;
            if (nums[l] <= nums[mid]) {
            if (target < nums[l] || target > nums[mid]) {
              l = mid + 1; // Remove left half
              } else {
             r = mid - 1; // Search left half
            
                     }
            }
            else {
    if (target > nums[mid] && target <= nums[r]) {
       l = mid + 1;  //search right half
    } else {
        r = mid - 1; // remove  right half
    }
}
        }
        return -1;
    }
}