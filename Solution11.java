/* 
Column Sum in a Matrix
Given a 2-D integer matrix mat[][] of size n*m. Return a list of integers where list[i] represents the sum of elements of the ith column of the matrix.

Examples:

Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [12, 15, 18]
Explanation: Column 1 -> 1+4+7=12, Column 2 -> 2+5+8=15, Column 3 -> 3+6+9=18 
Input: mat = [[1, 2], [10, 2], [3, 3]]
Output: [14, 7]
Explanation: Column 1 -> 1+10+3=14, Column 2 -> 2+2+3=7 
 */
public class Solution11
{
    public static int[] colSum(int mat[][]) {
        // Code Here
        int n = mat.length;
        int m = mat[0].length;
        
        int[] result = new int[m];
        for (int j = 0; j < m; j++) {
            int sum = 0;
                for (int i = 0; i < n; i++) {
                    sum += mat[i][j];
                }
                result[j] = sum;
             }
        return result;
    }

}