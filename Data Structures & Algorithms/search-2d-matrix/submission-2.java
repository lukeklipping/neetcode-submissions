class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int lowRow = 0;
        int highRow = matrix.length - 1;
        int row = -1;
        
        while(lowRow <= highRow){
            int mid = (highRow + lowRow) / 2;
            int lastCol = matrix[mid].length - 1;
            if(matrix[mid][0] <= target && target <= matrix[mid][lastCol]){
                row = mid;
                break;
            } else if(target < matrix[mid][0]){
                highRow = mid - 1;
            } else {
                lowRow = mid + 1;
            }
        }
        if(row == -1){
            return false;
        }
        int low = 0;
        int high = matrix[row].length - 1;
        while(low <= high){
            int mid2 = (high+low) / 2;

            if(matrix[row][mid2] == target){
                return true;
            } else if(matrix[row][mid2] < target){
                low = mid2 + 1;
            } else{
                high = mid2 - 1;
            }
        }

        return false;
    }
}
