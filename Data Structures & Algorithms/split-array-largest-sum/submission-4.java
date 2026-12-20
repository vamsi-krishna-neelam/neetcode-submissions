class Solution {
    public long method(int[] nums, int mid) {
        long sum = 0, count  = 1;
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
         // Approach :- Linear search gives TLE
    // TC :- O(N * S)
    // SC :- O(1)
      int l = 0, r = 0;
      for(int i : nums){
       l = Math.max(i,l);
       r += i;
      }
     for(int i=l;i<=r;i++){
        if(method(nums,i) <= k) return i;
     }
     return -1;

    // Approach :- Leftmost Binary Search
    // TC :- O(N log S)
    // SC :- O(1)
    //   int l = 0, r = 0;
    //   for(int i : nums){
    //    l = Math.max(i,l);
    //    r += i;
    //   }
    //   while(l <= r){
    //     int mid = l + (r - l) / 2;
    //     if(method(nums,mid) > k) l = mid + 1;
    //     else r = mid - 1;
    //   }  
    //   return l;
    }
}