package com.pratice.programs;

public class PalindromeNo {
    public static void main(String[] args){
        int no=121;
        int rem,rev=0;
        int temp=no;

        while(temp!=0){
            rem=temp%10;
            rev=rev*10+rem;
            temp=temp/10;

        }
        if(no==rev)
        {
            System.out.println("No is Palindrome:"+no);
        }
        else{
            System.out.println("No is not Palindrome:"+no);
        }

    }

}
