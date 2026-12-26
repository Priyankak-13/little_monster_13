class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[] rows = new int[m];
        int[] cols = new int[n];

        // Step 1: Find all zeros
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(matrix[i][j] == 0) {
                    rows[i] = -1;
                    cols[j] = -1;
                }
            }
        }

        // Step 2: Make rows and columns zero
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(rows[i] == -1 || cols[j] == -1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}