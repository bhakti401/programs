package com.pratice.programs;

public class SwappingNo {
    public static void main(String[] args)
    {
        int a=60;
        int b=80;

        a=a+b; //a=60+80=140
        b=a-b; //b=140-80=60
        a=a-b; //a=140-60=80
        System.out.println(" "+a);
        System.out.println(" "+b);
    }

}
