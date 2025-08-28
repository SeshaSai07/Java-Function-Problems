/* 
Row Sum in a Matrix

Given a 2-D integer matrix mat[][] of size n*m. Return a list of integers where list[i] represents the sum of elements of the ith row of the matrix.

Note: The sum of any row will remain within the range of an integer

Examples:

Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [6, 15, 24]
Explanation: Row 1 -> 1+2+3=6, Row 2 -> 4+5+6=15, Row 3 -> 7+8+9=24 
Input: mat = [[1, 2], [10, 2], [3, 3]]
Output: [3, 12, 6]
Explanation: Row 1 -> 1+2=3, Row 2 -> 10+2=12, Row 3 -> 3+3=6 
 */
public class Solution10 
{
    public static int[] rowSum(int mat[][]) {
        // Code here
        int n = mat.length;
        int m = mat[0].length;
        int [] result = new int[n];
        
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
                sum += mat[i][j];
            }
            result[i] = sum;
        }
        return result;
    }
    
}
