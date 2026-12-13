class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        int s = 0;               // Consider the 2D matrix as a 1D sorted array
        int e = m * n - 1;

        while(s <= e){
            int mid = s + (e - s)/2;     // Apply binary search

            int r = mid / n;             // calculated the row number
            int c = mid % n;             // calculated the row number
 
            if(matrix[r][c] == target){
                return true;
            }
            else if(target < matrix[r][c]){
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }
        return false;
    }
}