package com.snakeandladder.model;

import com.snakeandladder.model.enums.GameState;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final List<Snake> snakes;
    private final List<Ladder> ladders;
    private Map<Player, Cell> playerPositions;
    private int currentPlayerIndex;
    private GameState gameState;

    private Game(Builder b) {
        this.board = new Board(b.boardSize);
        this.players = b.players;
        this.snakes = b.snakes;
        this.ladders = b.ladders;
        this.playerPositions = new HashMap<>();
        this.currentPlayerIndex = 0;
        this.gameState = GameState.IN_PROGRESS;

        initialPlayerPositions();
    }

    public void initialPlayerPositions() {
        for (Player player: players) {
            playerPositions.put(player, board.getCell(0));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int boardSize;
        private List<Player> players;
        private List<Snake> snakes;
        private List<Ladder> ladders;

        public Builder boardSize(int boardSize) {
            this.boardSize = boardSize;
            return this;
        }

        public Builder players(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder snakes(List<Snake> snakes) {
            this.snakes = snakes;
            return this;
        }

        public Builder ladders(List<Ladder> ladders) {
            this.ladders = ladders;
            return this;
        }

        public Game build() {
            return new Game(this);
        }
    }

    public List<Player> getPlayers() {
        return players;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public GameState getGameState() {
        return gameState;
    }

    public int getCurrentPlayerPosition() {
        return playerPositions.get(players.get(currentPlayerIndex)).getNumber();
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public int rollDice() {
        return 1 + (int)(Math.random() * 6);
    }

    public void playTurn(int number) {
        Player currentPlayer = players.get(currentPlayerIndex);
        Cell currentCell = playerPositions.get(currentPlayer);

//        if (currentCell.getNumber() == 0 && (number != 1 && number != 6)) {
//            System.out.println("Only '1' and '6' unlocks.");
//            return;
//        }

        if (currentCell.getNumber() + number > board.getBoardSize()) {
            System.out.println("Exceeds last cell.");
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            return;
        }

        Cell newCell = board.getCell(currentCell.getNumber() + number);

        int snakeTail = checkSnakeBiteAndGetTail(newCell);
        if (snakeTail != 0) {
            System.out.println("Oops! A snake bit you :(");
            System.out.println("Move from " + newCell.getNumber() + " to " + snakeTail);

            newCell = board.getCell(snakeTail);
        }

        int ladderTop = checkLadderAndGetTop(newCell);
        if (ladderTop != 0) {
            System.out.println("Yeah! You climb the ladder :)");
            System.out.println("Move from " + newCell.getNumber() + " to " + ladderTop);

            newCell = board.getCell(ladderTop);
        }

        playerPositions.put(currentPlayer, newCell);

        if (isWinner(currentPlayer)) {
            setGameState(GameState.ENDED);
            return;
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    private boolean isWinner(Player currentPlayer) {
        int position = playerPositions.get(currentPlayer).getNumber();

        return position == board.getBoardSize();
    }

    private int checkSnakeBiteAndGetTail(Cell cell) {
        for (Snake s: snakes) {
            if (s.getMouth() == cell.getNumber()) {
                return s.getTail();
            }
        }

        return 0;
    }

    private int checkLadderAndGetTop(Cell cell) {
        for (Ladder l: ladders) {
            if (l.getBottom() == cell.getNumber()) {
                return l.getTop();
            }
        }

        return 0;
    }
}
