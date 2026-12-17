class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
    //    for(int i=0;i<matrix.length;i++){
    //     for(int j=0;j<matrix[i].length;j++){
    //         if(matrix[i][j] == target) return true;
    //     }
    //    } 
    //    return false;
        // Appraoch :- Standard Binary Search Appraoch
    // TC :- O(log(m * n))
    // SC :- O(1) 
        int l = 0, m = matrix[0].length, n = matrix.length,r = m * n - 1;
        while(l<=r){
            int mid = l + (r - l) / 2;
            int row = mid / m, col = mid % m;
            if(matrix[row][col] == target) return true;
            else if(matrix[row][col] < target) l = mid + 1;
            else r = mid - 1;
        }
       
       return false;

    }
}
