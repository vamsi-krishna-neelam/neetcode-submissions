class Solution {
     public int leftmost(int nums[],int target){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]<target) l = mid + 1;
            else r = mid - 1;
        }
         if(l >= nums.length || nums[l] != target) return -1;
        return l;
    }
    public int rightmost(int nums[],int target){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]<=target) l = mid + 1;
            else r = mid - 1;
        }
        if(r < 0 || nums[r] != target) return -1;
        return r;
    }
    public int[] searchRange(int[] nums, int target) {
        // Pattern: Binary Search
        // Sub-pattern: Boundary Binary Search
        // Techniques: Leftmostnums[mid] < target() and Rightmost(nums[mid] <= target) Occurrence
        // TC: O(log N)
        // SC: O(1)
        int lm = leftmost(nums,target),rm = rightmost(nums,target);
        return new int[]{lm,rm};
    }
}