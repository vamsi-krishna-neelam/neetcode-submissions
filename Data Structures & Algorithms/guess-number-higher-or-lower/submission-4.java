/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        // Appraoch :- Normal Linear Search
        // TC :- O(logN)
        // SC :- O(1)
        for(int i=1;i<=n;i++){
            if(guess(i) == 0) return i;
        }
        return -1;

        
        // Appraoch :- Normal Binary Search
        // TC :- O(logN)
        // SC :- O(1)
    //    int l = 1, r = n;
    //    while(l <= r){
    //     int mid = l + (r - l) / 2;
    //     int pick = guess(mid);
    //     if(pick == 0) return mid;
    //     else if(pick == 1) l = mid + 1;
    //     else if(pick == -1) r = mid - 1;
    //    } 
    //    return -1;
    }
}