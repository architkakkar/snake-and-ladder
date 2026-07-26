package com.snakeandladder;

import com.snakeandladder.model.*;
import com.snakeandladder.model.enums.GameState;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Game game = initializeGame();

        System.out.println("------ Let's Play Snake & Ladder ------");

        while (game.getGameState() == GameState.IN_PROGRESS) {
            Player currentPlayer = game.getPlayers().get(game.getCurrentPlayerIndex());

            System.out.println("\n" + currentPlayer.getName() + "'s turns. (Current Position: " + game.getCurrentPlayerPosition() + ")");

            System.out.print("Press any key to roll the dice: ");
            scanner.nextLine();

            int number;
            int total = 0;

            do {
                number = game.rollDice();
                total += number;

                if (number == 6) {
                    System.out.print("You got 6! Press any key to roll the dice again: ");
                    scanner.nextLine();
                }
            } while (number == 6 && total < 18);

            if (total > 6) {
                System.out.println("You cumulatively got: " + total);
            } else {
                System.out.println("You got: " + total);
            }

            game.playTurn(total);
        }

        if (game.getGameState() == GameState.ENDED) {
            Player currentPlayer = game.getPlayers().get(game.getCurrentPlayerIndex());

            System.out.println("Hurrah! " + currentPlayer.getName() + " won.");
        }

        scanner.close();
    }

    public static Game initializeGame() {
        int boardSize = 100;

        Player player1 = new Player("Archit", new Symbol('A'));
        Player player2 = new Player("Alka", new Symbol('N'));

        Snake s1 = new Snake(15, 3);
        Snake s2 = new Snake(48, 21);
        Snake s3 = new Snake(72, 39);
        Snake s4 = new Snake(98, 8);

        Ladder l1 = new Ladder(11, 42);
        Ladder l2 = new Ladder(23, 81);
        Ladder l3 = new Ladder(45, 67);
        Ladder l4 = new Ladder(79, 92);

        return Game.builder()
                .boardSize(boardSize)
                .players(List.of(player1, player2))
                .snakes(List.of(s1, s2, s3, s4))
                .ladders(List.of(l1, l2, l3, l4))
                .build();
    }
}