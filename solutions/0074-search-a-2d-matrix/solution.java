class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int m = matrix.length;        // number of rows
        int n = matrix[0].length;     // number of columns

        int low = 0;
        int high = (m * n) - 1;       // total elements minus 1

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Convert 1D virtual index 'mid' into 2D coordinates (row, col)
            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                low = mid + 1;        // search right half
            } else {
                high = mid - 1;       // search left half
            }
        }

        return false;
    }
}
