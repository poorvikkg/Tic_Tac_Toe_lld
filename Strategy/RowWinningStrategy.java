package Strategy;

import board.Board;
import board.Cell;
import board.Position;
import Player.player;

public class RowWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinnner(Board board, Position lastMove, player player) {

        int row = lastMove.getRow();

        for (int col = 0; col < board.getSize(); col++) {

            Cell cell = board.getCell(new Position(row, col));

            if (cell.getPiece().getPiceType() !=
                    player.getPiece().getPiceType()) {
                return false;
            }
        }

        return true;
    }
}