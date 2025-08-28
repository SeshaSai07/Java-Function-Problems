/* 
Magic Square
Given a n*n matrix mat[][] ,check whether the matrix is a magic square or not.

A Magic Square is a n x n matrix of distinct elements from 1 to n2 where the sum of any row, column, or diagonal is always equal to the same number.

Examples:

Input: mat = [[2, 7, 6], [9, 5, 1], [4, 3, 8]]
Output: "Magic Square"
Explanation: R1->2+7+6=15, R2->9+5+1=15, R3->4+3+8=15
             C1->2+9+4=15, C2->7+5+3=15, C3->6+1+8=15
             D1->2+5+8=15, D2=6+5+4=15
Input: mat = [[1, 2], [3, 4]]
Output: "Not a Magic Square"
Explanation: Sum of all rows and columns are not same.
Input: mat = [[1, 1, 1], [1, 1, 1], [1, 1, 1]]
Output: "Not a Magic Square"
Explanation: All sums are same but all elements from 1 to n2 are not present.
 */
public class Solution14 
{
    public static String magicSquare(int mat[][]) {
        // Code here
        int n = mat.length;
        int totalElements = n * n;
        
        boolean[] seen = new boolean[totalElements + 1];
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                int val = mat[i][j];
                if (val < 1  || val > totalElements || seen[val])
                {
                    return "Not a Magic Square";
                }
                seen[val] = true;
            }
        }
        
        int targetSum = 0;
        for (int j = 0; j < n; j++) 
        {
            targetSum += mat[0][j];
        }
        
        for (int i = 0; i < n; i++) 
        {
            int rowSum = 0;
            for (int j = 0; j < n; j++) 
            {
                rowSum += mat[i][j];
            }
            if (rowSum != targetSum) return "Not a Magic Square";
        }
        
        for (int j = 0; j < n; j++) 
        {
            int colSum  = 0;
            for (int i = 0; i < n; i++)
            {
                colSum += mat[i][j];
            }
            if (colSum != targetSum) return "Not a Magic Square";
        }
        
        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) 
        {
            diag1 += mat[i][i];
            diag2 += mat[i][n - 1 - i];
        }
        
        if (diag1 != targetSum || diag2 != targetSum)
        {
            return "Not a Magic Square";
        }
        return "Magic Square";
    }
}
