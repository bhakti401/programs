package com.pratice.programs;

public class PalindromeString {
    public static void main(String[] args){
        String rev="";
        String s="mom";

        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        if(s.equals(rev))
        {
            System.out.println("String is palindrome:");
        }
        else {
            System.out.println("String is not palindrome:");
        }

    }

}
