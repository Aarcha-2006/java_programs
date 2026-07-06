package oops.day11;

import java.util.Scanner;

class car1{
    int a;
    int b;
    public void add(){
        int a=10;
        int b=50;
        System.out.println(a+b);
    }
}
public class carrrr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        car1 c1=new car1();
        c1.a=sc.nextInt();
        c1.b=sc.nextInt();
        c1.add();
    }
}
