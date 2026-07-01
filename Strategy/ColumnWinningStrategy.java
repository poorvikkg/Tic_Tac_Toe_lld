package Strategy;

import board.Board;
import board.Cell;
import board.Position;
import Player.player;

public class ColumnWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinnner(Board board, Position lastMove, player player) {

        int col = lastMove.getCol();

        for (int row = 0; row < board.getSize(); row++) {

            Cell cell = board.getCell(new Position(row, col));

            if (cell.getPiece().getPiceType() !=
                    player.getPiece().getPiceType()) {
                return false;
            }
        }

        return true;
    }
}
