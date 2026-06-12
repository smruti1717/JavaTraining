package java1;
import java.util.Scanner;


public class Guessgame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Player 1, enter a secret number: ");
        int secret = sc.nextInt();

        int guess;
        int count = 0;

        do {
            System.out.print("Player 2, enter your guess: ");
            guess = sc.nextInt();

            count++;  

            if (guess < secret) {
                System.out.println("Guess Higher!");
            } 
            else if (guess > secret) {
                System.out.println("Guess Lower!");
            } 
            else {
                System.out.println("Correct Guess!");
            }

        } while (guess != secret);

        System.out.println("Congratulations! You've guessed the number in " + count + " attempts.");
 

        sc.close();
    }
}