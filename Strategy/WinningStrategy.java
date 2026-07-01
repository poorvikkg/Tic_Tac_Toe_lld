package Strategy;
import board.Board;
import Player.player;
import board.Position;

public interface WinningStrategy {
    
     boolean checkWinnner(Board board,Position last,player player);
}
