package com.xyz.learnkotlin.java_dsa;

import java.util.Arrays;


public class InterviewTest {

    public static void main(String[] args) {

        // 1) ---------------------- Pattern -------------------------


        // 2) -------------------- 2D Array : Matrix ---------------------

        int[][] twoD = new int[3][3];
        twoD[0] = new int[]{1, 2, 3};
        twoD[1] = new int[]{4, 5, 6};
        twoD[2] = new int[]{7, 8, 9};
        int[][] transposeMatrix = getTransposeMatrix(twoD);
        System.out.println("args = " + Arrays.toString(transposeMatrix));
    }

    private static int[][] getTransposeMatrix(int[][] A) {

        int rowSizeA = A.length;
        int colSizeA = A[0].length;
        int colSize = rowSizeA;
        int rowSize = colSizeA;

        int[][] a = new int[rowSize][colSize];

        for (int i = 0; i < rowSizeA; i++) {
            for (int j = 0; j < colSizeA; j++) {
                a[j][i] = A[i][j];
            }
        }
        return a;
    }


}
