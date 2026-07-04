package com.chess.console;

import com.chess.console.game.ChessGame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChessGame chessGame = new ChessGame();
        chessGame.start();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            if (chessGame.isOver()) {
                System.out.println("Game over. Start a new session to play again.");
                break;
            }
            System.out.print("Enter move (e.g. e2 e4, e7 e8 q for promotion) or quit: ");
            String command = scanner.nextLine().trim();
            if (command.equalsIgnoreCase("quit") || command.equalsIgnoreCase("exit")) {
                break;
            }
            String result = chessGame.play(command);
            System.out.println(result);
        }
        scanner.close();
    }
}
