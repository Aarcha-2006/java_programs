package day3;

import java.util.Scanner;
public class solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev =reverse(n);
        System.out.println(rev);
    }
        static int reverse(int n)
        {
        int rev=0;
        while(n!=0) {
            int pop = n % 10;
            n = n / 10;
            rev = rev * 10 + pop;
        }
            return(rev);
    }
}
