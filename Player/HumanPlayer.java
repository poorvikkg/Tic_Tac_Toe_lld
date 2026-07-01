package Player;

import board.Board;
import board.Position;
import java.util.Scanner;
import board.Piece;

public class HumanPlayer extends player {

    private static final Scanner scanner = new Scanner(System.in);

    public HumanPlayer(String name, Piece piece) {
        super(piece, name);
    }

    @Override
    public Position makeMove(Board board) {

        System.out.println(getName() + "'s Turn");
        System.out.print("Enter Row : ");
        int row = scanner.nextInt();

        System.out.print("Enter Column : ");
        int col = scanner.nextInt();

        return new Position(row, col);
    }
}