package com.java.training;

public class Terrain {
    public static void main(String[] args) {

        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = a.length;

        for (int i = 0; i < n; i++) {

            int min = a[i][0];
            int col = 0;

            for (int j = 1; j < n; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            boolean flag = true;

            for (int k = 0; k < n; k++) {
                if (a[k][col] > min) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Row: " + (i + 1));
                System.out.println("Column: " + (col + 1));
            }
        }
    }
}
