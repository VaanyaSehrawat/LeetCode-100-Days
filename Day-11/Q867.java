/*
Day 11 – 100 Days of LeetCode

Q867: Transpose Matrix
LeetCode Problem: 867
Difficulty: Easy
Topic: Array, Matrix

Approach:
- Find the number of rows (m) and columns (n) in the original matrix.
- Create a new matrix of size n x m.
- Traverse the original matrix using nested loops.
- Place each element at result[j][i] instead of result[i][j].
- This swaps the row and column positions of every element.

Time Complexity: O(m * n)
Space Complexity: O(m * n)
*/

class Solution {
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][] result = new int[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }
}