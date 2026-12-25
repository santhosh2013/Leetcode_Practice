package ArrayProblems;

import java.util.*;

public class PascalsTriangle {

    public static void main(String[] args) {
        System.out.println("numRows = 5: " + generate(5));

        System.out.println("numRows = 3: " + generate(3));

        System.out.println("numRows = 1: " + generate(1));
    }

    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> t=new ArrayList<>();
        for(int i=0;i<numRows;i++)
        {
            List<Integer> c=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {
                if(j==0||j==i)
                {
                    c.add(1);
                }
                else
                {
                    c.add(t.get(i-1).get(j-1)+t.get(i-1).get(j));
                }
            }
            t.add(c);
        }
        return t;
    }
}

   //118
  //T.C:O(n²)
 //S.C:O(n²)
//Row-by-Row Construction approach