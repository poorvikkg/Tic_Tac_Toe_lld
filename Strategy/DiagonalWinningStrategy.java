package Strategy;

import board.Board;
import board.Cell;
import board.Position;
import Player.player;

public class DiagonalWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinnner(Board board, Position lastMove, player player) {

        int size = board.getSize();
        int row = lastMove.getRow();
        int col = lastMove.getCol();

        // Check primary diagonal
        if (row == col) {

            boolean win = true;

            for (int i = 0; i < size; i++) {

                Cell cell = board.getCell(new Position(i, i));

                if (cell.getPiece().getPiceType() !=
                        player.getPiece().getPiceType()) {

                    win = false;
                    break;
                }
            }

            if (win) {
                return true;
            }
        }

        // Check secondary diagonal
        if (row + col == size - 1) {

            boolean win = true;

            for (int i = 0; i < size; i++) {

                Cell cell = board.getCell(new Position(i, size - 1 - i));

                if (cell.getPiece().getPiceType() !=
                        player.getPiece().getPiceType()) {

                    win = false;
                    break;
                }
            }

            if (win) {
                return true;
            }
        }

        return false;
    }
}