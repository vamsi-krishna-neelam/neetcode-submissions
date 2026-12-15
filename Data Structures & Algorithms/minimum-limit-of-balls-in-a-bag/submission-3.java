class Solution {
    public int method(int[] nums, int mid) {
        int sum = 0;
        for(int i : nums) sum += (i - 1) / mid;
        return sum;
    }
   public int minimumSize(int[] nums, int maxOperations) {
        // Appraoch :- Linear Search gives TLE
        // TC :- O(N × M)
        // SC :- O(1)
//     int l = 1,r = 1, ans = -1;
//     for(int i: nums) r = Math.max(r,i);
//    for(int i=l;i<=r;i++){
//         if(method(nums,i) <= maxOperations) return i;
       
//     }
//     return ans;



        // Appraoch :- Leftmost Binary Search
        // TC :- O(NlogM)
        // SC :- O(1)
    int l = 1,r = 1;
    for(int i: nums) r = Math.max(r,i);
    while(l <= r){
        int mid = l + (r - l) / 2;
        if(method(nums,mid) > maxOperations) l = mid + 1;
        else r = mid - 1;
    }
    return l;
    }
}
