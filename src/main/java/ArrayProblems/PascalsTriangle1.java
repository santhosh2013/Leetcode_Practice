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
        ArrayList<ArrayList<Long>> t = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Long> c = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    c.add(1L);
                } else {
                    long above = t.get(i - 1).get(j - 1) + t.get(i - 1).get(j);
                    c.add(above);
                }
            }
            t.add(c);
        }
        return t;
    }
}

  //T.C:O(n²)
 //S.C:O(n²)
//Row-by-Row Construction approach