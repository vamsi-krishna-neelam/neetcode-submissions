class Solution {
    public int mySqrt(int x) {
        // return (int)Math.pow(x,0.5);
        // Approach :- Linear Search Appraoch
        // TC :- O(√X)
        // SC :- O(1)
        // long ans = 0;
        // for(long i = 1;i <= x;i++){
        //     if((i * i) == x) return (int)i;
        //     else if((i * i) > x){
        //      ans = i-1;
        //     break;
        //     }

        // }
        
        // return (int)ans;
        // Approach :- RightMost Binary Search Appraoch
        // TC :- O(logN)
        // SC :- O(1)
        long l = 1, r = x;
        while(l <= r){
             long mid = l + (r - l) / 2;
            if((mid * mid) <= x) l = mid + 1;
            else r = mid - 1;
        }
        return (int)r;
    }
}