package com.pratice.programs;

public class ReverseNo {
    public static void main(String []args){
        int no=134;
        int rem,rev=0;

        while(no!=0){
            rem=no%10;
            rev=rev*10+rem;
            no=no/10;
        }
        System.out.println("reverse no is:"+rev);
    }
}
