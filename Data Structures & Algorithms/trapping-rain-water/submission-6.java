class Solution {
    public int trap(int[] height) {
        // TC -> O(N^2) Brute Force Appraoch
        // SC -> O(1) it will gives TLE
        // int max = 0;
        // for(int i=0;i<height.length;i++){
        //     int leftmax = 0,rightmax = 0;
        //     for(int j=i;j>=0;j--){
        //         leftmax = Math.max(height[j],leftmax);
        //     }
        //     for(int j=i;j<height.length;j++){
        //         rightmax = Math.max(height[j],rightmax);
        //     }
        //     max += Math.min(leftmax,rightmax) - height[i];
        // }
        // return max;


        // TC -> O(N) -> Two Pointer Appraoch
        // SC -> O(N) 
        int leftmax[] = new int[height.length];
        int rightmax[] = new int[height.length];
        int max = 0,result = 0;
        for(int i=0;i<height.length;i++){
            max = Math.max(max,height[i]);
            leftmax[i] = max;
        }
        max = 0;
        for(int i=height.length-1;i >= 0;i--){
            max = Math.max(max,height[i]);
            rightmax[i] = max;
        }
        for(int i=0;i<height.length;i++){
            result += Math.min(leftmax[i],rightmax[i]) - height[i];
        }
        return result;

         
    }
}
