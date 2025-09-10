package com.test.excercisedemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class ExerciseDemoApplication {

    public static void GuestNumber() throws IllegalStateException{
        Scanner scanner = new Scanner(System.in);
        int number = 1 + (int) (15 * Math.random());

        int K = 5;
        System.out.println("Hey dude choose a number between 1 to 15.");
        System.out.println("You have attempts " + K + " to guess the correct number.");

        for (int i = 0; i < K; i++) {
            System.out.println("Enter your guess: ");
            int guess = scanner.nextInt();
            if (guess == number) {
                System.out.println("Holy shit Dude! You guessed correctly finally you did this!");
                scanner.close();
                return;
            }
            else if (guess > number) {
                System.out.println("Hey Dude your guess is too high!");
            }
            else {
                System.out.println("Hey Dude your guess is too low!");
            }
        }
        System.out.println("You have used all attempts! the correct number is " + number);
        scanner.close();
    }

    public static void main(String[] args) {
        SpringApplication.run(ExerciseDemoApplication.class, args);
        try {
            GuestNumber();
        }catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }

    }

}
