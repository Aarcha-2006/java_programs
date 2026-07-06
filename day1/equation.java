package day1;

import java.util.Scanner;
public class equation
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("no.of ducks:");
        int a=sc.nextInt();
        System.out.println("Time");
        int b=sc.nextInt();
        int c=b/5;
        int d=c*a;
        System.out.println(d);
    }
}
