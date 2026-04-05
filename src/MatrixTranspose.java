   
import java.util.Scanner;

public class MatrixTranspose {

    // Task: Find the transpose of an N x N matrix in-place
    public void transpose(int[][] mat, int n) {
        // We only iterate through the 'upper triangle' of the matrix
        for (int i = 0; i < n; i++) {
            // Notice j starts at i + 1. 
            // We don't touch the main diagonal, and we avoid double-swapping.
            for (int j = i + 1; j < n; j++) {
                // Swap mat[i][j] with mat[j][i]
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read matrix size N
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[][] mat = new int[n][n];
            
            // Read matrix elements
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    mat[i][j] = sc.nextInt();
                }
            }
            
            MatrixTranspose solver = new MatrixTranspose();
            solver.transpose(mat, n);
            
            // Output the transposed matrix
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(mat[i][j] + (j == n - 1 ? "" : " "));
                }
                System.out.println();
            }
        }
        
        sc.close();
    }
}
