package day4;

import java.util.Scanner;

public class pattern2 {
    public static void main (String[]args)
    {
        int n=5;
        for(int i=0 ;i<n;i++){
            for(int j=n;j>n-i;j--){
                System.out.print(" ");
            }
            for(int k=n;k>=i;k--){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
