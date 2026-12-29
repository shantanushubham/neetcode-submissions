class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        MatrixMeta matrixMeta = new MatrixMeta(matrix);
        int left = 0;
        int right = matrixMeta.lengthOf1D;
        return this.binarySearchMatrix(matrixMeta, left, right, target) != null;
    }

    private MatrixCoordinate binarySearchMatrix(MatrixMeta matrixMeta, int left, int right, int target) {
        if (right >= left) {
            int mid = left + (right - left) / 2;
            MatrixCoordinate midCoordinate = matrixMeta.getCoordinate(mid);
            if (midCoordinate.val() == target) {
                return midCoordinate;
            }
            if (target < midCoordinate.val()) {
                return this.binarySearchMatrix(matrixMeta, left, mid - 1, target);
            }
            return this.binarySearchMatrix(matrixMeta, mid + 1, right, target);
        }
        return null;
    }
}

class MatrixMeta {

    int noOfRows;
    int noOfCols;
    int[][] matrix;
    int lengthOf1D;

    public MatrixMeta(int[][] matrix) {
        this.matrix = matrix;
        this.noOfRows = matrix.length;
        this.noOfCols = matrix[0].length;
        this.lengthOf1D = this.noOfRows * this.noOfCols - 1;
    }

    public MatrixCoordinate getCoordinate(int indexIn1D) {
        int row = indexIn1D / this.noOfCols;
        int col = indexIn1D % this.noOfCols;
        return new MatrixCoordinate(row, col, this.matrix[row][col]);
    }

}

record MatrixCoordinate(int row, int col, int val) {
}
