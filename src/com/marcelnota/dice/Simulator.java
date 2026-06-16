package com.marcelnota.dice;
import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;


public class Simulator {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        boolean appCompleted = false;


        do {
            try {
                System.out.println("How many dice you want to roll? ");
                int diceNumber = input.nextInt();

                appCompleted = true;

                System.out.println("About to roll " + diceNumber + " dice");

                Random rand = new Random();

                for (int i = 0; i < diceNumber; i++) {

                    int rolledNumber = rand.nextInt(6) + 1; // to exclude the 0
                    System.out.println(display(rolledNumber));
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid number. Please only enter integers (0-100) and try again.");
                input.next();
            }
        }while (!appCompleted);
    }

    static String display(int  value){
        return switch (value){
            case 1 -> "---------\n|       |\n|   o   |\n|       |\n---------";
            case 2 -> "---------\n| o     |\n|       |\n|     o |\n---------";
            case 3 -> "---------\n| o     |\n|   o   |\n|     o |\n---------";
            case 4 -> "---------\n| o   o |\n|       |\n| o   o |\n---------";
            case 5 -> "---------\n| o   o |\n|   o   |\n| o   o |\n---------";
            case 6 -> "---------\n| o   o |\n| o   o |\n| o   o |\n---------";
            default -> "Not a valid die value ";
        };
    }
}
