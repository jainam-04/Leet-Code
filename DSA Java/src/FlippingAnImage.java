// https://leetcode.com/problems/flipping-an-image/

import java.util.Arrays;
import java.util.Scanner;

public class FlippingAnImage {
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
        System.out.println("Result: " + Arrays.deepToString(flipAndInvertImage(arr)));
        sc.close();
    }

    public static int[][] flipAndInvertImage(int[][] image){
        for(int i = 0; i < image.length; i++){
            int start = 0;
            int end = image[i].length - 1;
            while(start <= end){
                int temp = image[i][start];
                image[i][start] = image[i][end];
                image[i][end] = temp;
                start++;
                end--;
            }
            for(int j = 0; j < image[i].length; j++){
                if(image[i][j] == 0){
                    image[i][j] = 1;
                }
                else{
                    image[i][j] = 0;
                }
            }
        }
        return image;
    }
}
