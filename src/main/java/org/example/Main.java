package org.example;

import java.util.Scanner;

import static java.lang.Thread.sleep;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Приветствую, ты попал в игру Handman!!!");
        System.out.println("Твоя задача откгадать загаданное слово");
        System.out.println("Готов поиграть: (y/n):");
        Scanner scanner = new Scanner(System.in);
        //WordProvider wordProvider = new WordProvider();

        Game game;


        while (true){
            String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("y")) {
            WordProvider wordProvider = new WordProvider();
            game = new Game(scanner, wordProvider);
            System.out.println("Игра загружается...");
            sleep(1000);
            game.start();
            System.out.println("Хотите сыграть еще? (y/n):");

        } else if (answer.equalsIgnoreCase("n")){
            System.out.println("Выход из игры");
            break;
        } else {
            System.out.println("Вы ввели некорректный символ, попробуйте снова.");
        }
        }
        scanner.close();
      }

}
