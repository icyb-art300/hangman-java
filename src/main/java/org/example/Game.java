package org.example;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Game {
    Scanner scanner;
    String secretWord;
    char[] guessedWord;
    private int mistakes = 0;
    Set<Character> usedLetters;
    Drawer drawer;
    private final WordProvider wordProvider;

    public Game(Scanner scanner, WordProvider wordProvider) {
        this.scanner = scanner;
        this.wordProvider = wordProvider;
    }

    public void initializeGame() {
        //WordProvider wordProvider = new WordProvider();
        secretWord = wordProvider.getRandomWord();
        guessedWord = new char[secretWord.length()];
        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '_';
        }
        usedLetters = new HashSet<Character>();
        drawer = new Drawer();

    }

    public void guessedWord(char letter) {
        int guessedLetter = 0;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == letter) {
                guessedWord[i] = letter;
                guessedLetter++;
            }
        }
        if (guessedLetter == 0) {
            mistakes++;
        }
    }

    public void finishGame() {
        this.clearScreen();
        System.out.println("Ура, вы угадали слово \u001B[1m" + secretWord + "\u001B[0m");
    }

    public void loseGame() {
        this.clearScreen();
        System.out.println("Вы проиграли!");
        System.out.println(drawer.draw(mistakes));
        System.out.println("Слово было - \u001B[1m" + secretWord + "\u001B[0m");
    }

    public void loopGame() {
        while (true) {
            this.clearScreen();
            System.out.println(drawer.draw(mistakes));;

            this.printGameInfo();
            System.out.println("Введите предполагаемую букву:");
            String input = scanner.nextLine();
            if (input.length() > 1) {this.pause(1); continue;}
            if (input.length() == 0) {this.pause(3); continue;}
            char letter = input.charAt(0);
            if (usedLetters.contains(letter)){
                this.pause(2); continue;
            }

            usedLetters.add(letter);
            this.guessedWord(letter);
            if (secretWord.equals(String.valueOf(guessedWord))) {
                finishGame();
                break;
            }
            if (mistakes >= 7) {
                loseGame();
                break;
            }
        }
    }

    public void start() {
        this.initializeGame();
        this.loopGame();
    }

    void pause(int num) {
        switch (num) {
            case 1:
                System.out.println("Вы ввели больше одного символа!"); break;
            case 2:
                System.out.println("Вы ввели букву которая уже вводилась"); break;
            case 3:
                System.out.println("Вы ввели пустое значение!"); break;
        }
        System.out.println("Нажмите Enter для продолжения...");
        String input = scanner.nextLine();
    }

    void clearScreen() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    void printGameInfo() {
        System.out.println("Вам нужно отгадать слово из " + secretWord.length() + " букв.");
        System.out.println();
        System.out.println("У вас ошибок: " + mistakes);
        System.out.print("Вы ввели такие буквы; ");
        usedLetters.forEach(letter2 -> System.out.print(letter2 + " "));
        System.out.println();
        System.out.println("Загаданное слово: ");
        System.out.println();
        System.out.println("             \u001B[1m"+String.valueOf(guessedWord)+"\u001B[0m");
        System.out.println();
    }

}
