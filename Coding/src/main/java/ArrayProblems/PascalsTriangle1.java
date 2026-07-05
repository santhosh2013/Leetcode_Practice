package ArrayProblems;

import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class PascalsTriangle1 {

    public static void main(String[] args) {
        System.out.println("n = 5: " + printPascal(5));

        System.out.println("n = 3: " + printPascal(3));

        System.out.println("n = 1: " + printPascal(1));
    }

    public static ArrayList<ArrayList<Long>> printPascal(int n) {
        ArrayList<ArrayList<Long>> triangle = new ArrayList<>();
        for (int row = 0; row < n; row++) {
            ArrayList<Long> currentRow = new ArrayList<>();
            for (int col = 0; col <= row; col++) {
                if (col == 0 || col == row) {
                    currentRow.add(1L);
                } else {
                    long above = triangle.get(row - 1).get(col - 1) + triangle.get(row - 1).get(col);
                    currentRow.add(above);
                }
            }
            triangle.add(currentRow);
        }
        return triangle;
    }
}

  //T.C:O(n²)
 //S.C:O(n²)
//Row-by-Row Construction approach