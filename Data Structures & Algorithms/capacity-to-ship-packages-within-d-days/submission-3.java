class Solution {
    public int requireDays(int[] weights, int capacity) {
    int curWeight = 0, requireDays = 1;
    for(int weight : weights){
        if(curWeight + weight > capacity){
            requireDays++;
            curWeight = 0;
        }
        curWeight += weight;
    }
    return requireDays;
    }
    public int shipWithinDays(int[] weights, int days) {
        // Pattern :- LeftMost Pattern
        // TC :- O(N)
        // SC :- O(1)
        int l  = 0,r = 0;
        for(int weight : weights){
            l = Math.max(l,weight);
            r += weight;
        }
        while(l <= r){
            int mid = l + (r-l) / 2;
            if(requireDays(weights,mid) > days) l = mid + 1;
            else r = mid - 1;
        }
        return l;
    }
}