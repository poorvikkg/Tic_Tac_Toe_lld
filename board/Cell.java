package board;

public class Cell {
    
    private Position position;

    private Piece piece;

    public Cell(Position position, Piece piece){
        this.position=position;
        this.piece=piece;
    }

    public Position getPosition(){
        return position;
    }

    public Piece getPiece(){
        return piece;
    }

    public void setPiece(Piece piece){
        this.piece=piece;
    }

    public boolean isEmpty(){
        return piece.getPiceType()==PieceType.EMPTY;
    }

    public void clear(){
        piece.setPieceType(PieceType.EMPTY);
    }

     @Override
     public String toString() {

       if (piece.getPiceType() == PieceType.EMPTY) {
        return "-";
      }

      return piece.getPiceType().toString();
    }
}
