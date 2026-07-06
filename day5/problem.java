package day5;

import java.util.Scanner;

public class problem {
    public static void main(String[]args)
    {
        int[]arr=new int[]{3,8,6,5,9};
        int sum=0;
        float avg;
        for(int num:arr)
        {
            sum=sum+num;
        }
        avg=sum/arr.length;
        System.out.println(avg);
        System.out.println("sum:"+sum);
    }
}
