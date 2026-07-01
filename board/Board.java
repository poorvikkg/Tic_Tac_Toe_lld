package board;

import java.util.ArrayList;
import java.util.List;



public class Board {

    private final int size;
    private final Cell[][] cells;

    public Board(int size) {

        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be greater than zero bro");
        }

        this.size = size;
        this.cells = new Cell[size][size];

        initializeBoard();
    }

    private void initializeBoard() {

        

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                cells[row][col] = new Cell(new Position(row, col), new Piece(PieceType.EMPTY));
            }
        }
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(Position position) {

        if (!isValidPosition(position)) {
            throw new IllegalArgumentException("Invalid Position");
        }

        return cells[position.getRow()][position.getCol()];
    }

    public boolean isValidPosition(Position position) {

        if (position == null) {
            return false;
        }

        int row = position.getRow();
        int col = position.getCol();

        return row >= 0 &&
               row < size &&
               col >= 0 &&
               col < size;
    }

    public boolean isCellEmpty(Position position) {

        if (!isValidPosition(position)) {
            return false;
        }

        return getCell(position).isEmpty();
    }

    public boolean placePiece(Position position, Piece piece) {

        if (!isValidPosition(position)) {
            return false;
        }

        if (!isCellEmpty(position)) {
            return false;
        }

        getCell(position).setPiece(piece);
        return true;
    }

    public void clearCell(Position position) {

        if (!isValidPosition(position)) {
            return;
        }

        getCell(position).clear();
    }

    public List<Position> getAvailableMoves() {

        List<Position> availableMoves = new ArrayList<>();

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                if (cells[row][col].isEmpty()) {

                    availableMoves.add(new Position(row, col));
                }
            }
        }

        return availableMoves;
    }

    public boolean isBoardFull() {

        return getAvailableMoves().isEmpty();
    }

    public void printBoard() {

        System.out.println();

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                System.out.print(cells[row][col] + " ");

                if (col != size - 1) {
                    System.out.print("| ");
                }
            }

            System.out.println();

            if (row != size - 1) {

                for (int col = 0; col < size; col++) {

                    System.out.print("--");

                    if (col != size - 1) {
                        System.out.print("+");
                    }
                }

                System.out.println();
            }
        }

        System.out.println();
    }
}