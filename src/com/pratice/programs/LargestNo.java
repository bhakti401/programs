package com.pratice.programs;

public class LargestNo {
    public static void main(String[] args) {
        int[] arr = {4, 6, 78, 45, 23, 98};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Largest no is:" + max);
    }
}
