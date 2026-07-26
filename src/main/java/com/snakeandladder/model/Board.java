package com.snakeandladder.model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int boardSize;
    private final List<Cell> cells;

    public Board(int boardSize) {
        this.boardSize = boardSize;
        this.cells = new ArrayList<>();

        for (int i = 0; i <= boardSize; i++) {
            Cell cell = new Cell(i);
            cells.add(cell);
        }
    }

    public int getBoardSize() {
        return boardSize;
    }

    public Cell getCell(int position) {
        return cells.get(position);
    }
}
