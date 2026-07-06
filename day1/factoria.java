package day1;

import java.util.Scanner;
public class factoria{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int fact=1;
        for(int i=1;i<=a;i++)
        {
            fact*=i;
        }
        System.out.println("fact:"+fact);
    }
}
