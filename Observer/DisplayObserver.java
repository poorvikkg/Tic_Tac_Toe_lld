package Observer;

import board.Board;
import board.Position;
import Player.player;

public class DisplayObserver implements GameObserver {

    @Override
    public void onMove(Board board,Position position,player player) {

        System.out.println();

        System.out.println(player.getName()+ " played at "+ position);

        board.printBoard();
    }
}