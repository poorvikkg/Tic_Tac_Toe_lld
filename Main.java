import java.util.ArrayList;
import java.util.List;

import board.Board;
import Builder.BoardBuilder;
import Game.Game;
import Observer.DisplayObserver;
import Observer.GameObserver;
import board.PieceType;
import Player.player;
import Player.PlayerFactory;
import Player.PlayerType;
import Strategy.ColumnWinningStrategy;
import Strategy.DiagonalWinningStrategy;
import Strategy.RowWinningStrategy;
import Strategy.WinningStrategy;

public class Main {

    public static void main(String[] args) {

   
        Board board = new BoardBuilder().setSize(3)
                .build();

        
        player player1 = PlayerFactory.createPlayer(
                PlayerType.HUMAN,
                "Poorvik",
                PieceType.X
        );

        player player2 = PlayerFactory.createPlayer(
                PlayerType.BOT,
                "Computer",
                PieceType.O
        );

        List<player> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        
        List<WinningStrategy> strategies = new ArrayList<>();
        strategies.add(new RowWinningStrategy());
        strategies.add(new ColumnWinningStrategy());
        strategies.add(new DiagonalWinningStrategy());

        // observers
        List<GameObserver> observers = new ArrayList<>();
        observers.add(new DisplayObserver());
   


        Game game = new Game(
                board,
                players,
                strategies,
                observers
        );

        game.play();
    }
}