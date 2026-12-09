class Solution {
    public long division(int nums[],int k){
        long sum = 0;
        for(int i:nums) sum += (i+k-1)/k;
        return sum;
    }
    public int minEatingSpeed(int[] piles, int h) {
    //    int k = 1;
    //    while(k != 0){
    //     int sum = 0;
    //     for(int i : piles) sum += (i+k-1)/k;
    //     if(sum <= h) break;
    //     k++;
    //    } 
    //    return k;

    int l = 1,r = Integer.MIN_VALUE;
    for(int i:piles) r = Math.max(i,r);
    while(l <= r){
        int mid = l+(r-l)/2;
        if(division(piles,mid) > h) l = mid + 1;
        else r = mid - 1;
    }
    return l;
    }
}
