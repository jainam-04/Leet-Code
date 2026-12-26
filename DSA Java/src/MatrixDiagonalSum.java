// https://leetcode.com/problems/matrix-diagonal-sum/description/

import java.util.Scanner;

public class MatrixDiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows :- ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns :- ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for(int i = 0; i < rows; i++){
            System.out.print("Enter " + cols + " elements in the array :- ");
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Result: " + diagonalSum(arr));
        sc.close();
    }

    public static int diagonalSum(int[][] mat){
        int sum;
        int diagonal1 = 0;
        int diagonal2 = 0;
        for(int i = 0, j = 0; i < mat.length; i++, j++){
            diagonal1 += mat[i][j];
        }
        for(int i = 0, j = mat.length - 1; i < mat.length; i++, j--){
            diagonal2 += mat[i][j];
        }
        sum = diagonal1 + diagonal2;
        if(mat.length % 2 != 0){
            return sum - mat[mat.length / 2][mat.length / 2];
        }
        else{
            return sum;
        }
    }
}