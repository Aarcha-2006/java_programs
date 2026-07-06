package day1;

import java.util.Random;
import java.util.Scanner;

public class gameguess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int guess;
        int key = rand.nextInt(100);
        do {
            System.out.println("enter the number:");
            guess = sc.nextInt();
            if (guess > key) {
                System.out.println(guess + "is high");
            } else if (guess < key) {
                System.out.println(guess + "istoo low:");
            } else {
                System.out.println("you got the number:");
            }
        }
        while (guess < 100);
    }
}


