package day1;

import java.util.Scanner;
public class inverse
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Principal :");
        int P=sc.nextInt();
        System.out.println("rate:");
        int R=sc.nextInt();
        System.out.println("no.of years:");
        int N=sc.nextInt();
        int S=P*N*R/100;
        System.out.println(S);
    }
}
