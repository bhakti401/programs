package com.pratice.programs;

public class SecondLargestNo {
    public static void main(String[] args){
        int[]arr={34,78,45,43,24};
        int temp;

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]<arr[j])
                {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("Second Largest no:"+arr[1]);
    }
}
