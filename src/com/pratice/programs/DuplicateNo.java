package com.pratice.programs;

import java.util.HashSet;
import java.util.Set;

public class DuplicateNo {
    public static void main(String[] args) {

        int[] arr = {3, 6, 4, 5, 3, 5};
        System.out.println("Duplicate no are:");

        Set<Integer> s = new HashSet<>();
        for (int no : arr) {
            if (s.add(no) == false) {
                System.out.println(no + " ");
            }

        }
    }
}