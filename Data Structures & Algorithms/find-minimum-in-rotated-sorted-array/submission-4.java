class Solution {
    public int findMin(int[] nums) {
        // Arrays.sort(nums);
        // return nums[0];
        // Appraoch : Linear Search
        // TC :- O(N)
        // SC :- O(1)
        // int min = Integer.MAX_VALUE;
        // for(int i : nums){
        //     if(i < min) min = i;
        // }
        // return min;

        // Appraoch : Binary Search
        // TC :- O(logN)
        // SC :- O(1)
        int l = 0, r = nums.length - 1;
        while(l < r){
            int mid = l + (r - l) / 2;
            if(nums[mid] > nums[r]) l = mid + 1;
            else r = mid;
        }
        return nums[r];
    }
}