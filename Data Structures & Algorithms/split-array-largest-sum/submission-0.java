class Solution {
    public int method(int[] nums, int mid) {
        int count = 1, sum = 0;
        for(int i : nums){
            sum += i;
            if(sum > mid){
                count++;
                sum = i;
            }
        }
        return count;
    }
    public int splitArray(int[] nums, int k) {
    // Approach :- Leftmost Binary Search
    // TC :- O(N log S)
    // SC :- O(1)
    int l = 0, r = 0;
    for(int i : nums){
        l = Math.max(i,l);
        r += i;
    }
    while(l <= r){
        int mid = l + (r - l) / 2;
        if(method(nums,mid) > k) l = mid + 1;
        else r = mid - 1;
    }
    return l;
    }
}