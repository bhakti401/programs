package com.pratice.programs;

public class PrimeNo {
    public static void main(String []args){
        int temp=0;
        int no=44;

        for(int i=2;i<=no-1;i++){
            if(no%i==0)
            {
                temp=temp+1;
            }
        }
        if(temp==0)
        {
            System.out.println( "prime no:"+no);
        }
        else {
            System.out.println("Not prime no:"+no);
        }
    }
}
