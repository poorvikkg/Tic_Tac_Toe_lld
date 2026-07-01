package Player;
import board.Piece;
import board.Position;
import board.Board;

public abstract class player {
    private Piece piece;
    private String name;

    public player(Piece piecetype,String name){
        this.name=name;
        this.piece=piecetype;
    }

    public String getName(){
        return name;

    }

    public Piece getPiece(){
        return piece;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setPieceType(Piece piecetype){
        this.piece=piecetype;
    }

    public abstract Position makeMove(Board board);
}
