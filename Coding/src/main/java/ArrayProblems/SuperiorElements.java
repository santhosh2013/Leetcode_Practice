package ArrayProblems;

import java.util.*;

public class SuperiorElements {

    public static void main(String[] args) {
        System.out.println("Test 1: " + superiorElements(new int[]{1, 2, 3, 2}));
        System.out.println("Test 2: " + superiorElements(new int[]{1, 2, 2, 1}));
        System.out.println("Test 3: " + superiorElements(new int[]{5, 4, 3}));
        System.out.println("Test 4: " + superiorElements(new int[]{16, 17, 4, 3, 5, 2}));
        System.out.println("Test 5: " + superiorElements(new int[]{7}));
    }

    public static List<Integer> superiorElements(int[] a) {
        int n=a.length;
        List<Integer> b=new ArrayList<>();
        int m=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--)
        {
            if(a[i]>m)
            {   b.add(a[i]);
                m=a[i];
            }
        }
        Collections.sort(b);
        return b;
    }
}

  //T.C:O(n + k log k)
 //S.C:O(k)
//Right-to-Left Max Tracking approach