package Observer;

import board.Board;
import board.Position;
import Player.player;

public interface GameObserver {

    void onMove(Board board, Position position, player player);
}