package com.marcelnota.wordgame;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
    String[] words = {"java" , "programming" , "class" , "computer" , "method"};
    WordGuessingGame game = new WordGuessingGame(words, 10);

    Scanner input = new Scanner(System.in);
    boolean shouldPlayAgain = false;

    int wins = 0;
    int losses = 0;

    do {
        String result = game.play();

        if(result.equals("Win")){
            wins += 1;
        }else {
            losses += 1;
        }

        System.out.println("Wins: " + wins +  " losses: " + losses);
        System.out.print("would you like to play again? (y/n): ");
        char playAgain = input.nextLine().toLowerCase().charAt(0);

        shouldPlayAgain = playAgain == 'y';
    }while (shouldPlayAgain);

    game.play();

    }
}
