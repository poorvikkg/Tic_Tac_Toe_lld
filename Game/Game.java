package Game;

import java.util.List;

import board.Board;
import board.Position;
import Observer.GameObserver;
import Player.player;
import Strategy.WinningStrategy;

public class Game {

    private final Board board;
    private final List<player> players;
    private final List<WinningStrategy> winningStrategies;
    private final List<GameObserver> observers;

    private int currentPlayerIndex;
    private GameState gameState;
    private player winner;

    public Game(Board board,List<player> players,
                List<WinningStrategy> winningStrategies,
                List<GameObserver> observers) {

        this.board = board;
        this.players = players;
        this.winningStrategies = winningStrategies;
        this.observers = observers;

        this.currentPlayerIndex = 0;
        this.gameState = GameState.IN_PROGRESS;
        this.winner = null;
    }

    public void play() {

        board.printBoard();

        while (gameState == GameState.IN_PROGRESS) {

            player currentPlayer = players.get(currentPlayerIndex);

            Position move = currentPlayer.makeMove(board);

            boolean placed =
                    board.placePiece(move, currentPlayer.getPiece());

            if (!placed) {

                System.out.println("Invalid Move! Try Again.");
                continue;
            }

            notifyObservers(move, currentPlayer);

            checkWinner(move, currentPlayer);

            if (gameState == GameState.WON) {
                break;
            }

            if (board.isBoardFull()) {
                gameState = GameState.DRAW;
                break;
            }

            switchPlayer();
        }

        announceResult();
    }

    private void checkWinner(Position move, player player) {

        for (WinningStrategy strategy : winningStrategies) {

            if (strategy.checkWinnner(board, move, player)) {

                winner = player;
                gameState = GameState.WON;
                return;
            }
        }
    }

    private void notifyObservers(Position move, player player) {

        for (GameObserver observer : observers) {

            observer.onMove(board, move, player);
        }
    }

    private void switchPlayer() {

        currentPlayerIndex =
                (currentPlayerIndex + 1) % players.size();
    }

    private void announceResult() {

        System.out.println();

        if (gameState == GameState.WON) {

            System.out.println("-------------------");
            System.out.println("Winner : " + winner.getName());
            System.out.println("Piece  : " + winner.getPiece());
            System.out.println("--------------------------");

        } else {

            System.out.println("-------------------");
            System.out.println("Game Drawed bro,Better luck next time");
            System.out.println("-----------------------------");
        }
    }

    public Board getBoard() {
        return board;
    }

    public GameState getGameState() {
        return gameState;
    }

    public player getWinner() {
        return winner;
    }
}