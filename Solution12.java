/* 
Print Matrix in snake Pattern
Given a matrix mat[][] of size n x n. Print the elements of the matrix in the snake like pattern depicted below.
Examples :

Input: n = 3, mat[][] = [[45, 48, 54], [21, 89, 87], [70, 78, 15]]
Output: [45, 48, 54, 87, 89, 21, 70, 78, 15] 
Explanation: Printing it in snake pattern will lead to the output as [45, 48, 54, 87, 89, 21, 70, 78, 15] 
.
Input: n = 2, mat[][] = [[1, 2], [3, 4]]
Output: [1, 2, 4, 3] 
Explanation: Printing it in snake pattern will give output as [1, 2, 4, 3]..
 */
import java.util.ArrayList;
public class Solution12 
{
    static ArrayList<Integer> snakePattern(int matrix[][]) {
        // code here
      
        int n = matrix.length;
        int m = matrix[0].length;
        int total = n * m;
        
        ArrayList<Integer> result = new ArrayList<>();
        
        for (int i = 0; i < total; i++) result.add(0);
        int k = 0;
         
        for (int i = 0; i < n; i++) 
        {
            if (i % 2 == 0) 
            {
                for (int j = 0; j < m; j++) 
                {
                    result.set(k++ , matrix[i][j]);
                }
            } 
            else 
            {
                for (int j = m - 1; j >= 0; j--) 
                {
                    result.set(k++ , matrix[i][j]);
                }
            }
        }
        return result;
    }
    
}
