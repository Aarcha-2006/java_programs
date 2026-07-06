package day2;

import java.util.Scanner;
public class product
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int product = 1;
        for (; n != 0; n = n / 10) {
            product *= n % 10;
        }
        System.out.println(product);
    }
}