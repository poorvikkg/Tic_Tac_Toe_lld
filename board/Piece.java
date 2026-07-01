package board;

public class Piece {
    
    private PieceType piecetype;

    public Piece(PieceType piecetype){
        this.piecetype=piecetype;
    }

    public PieceType getPiceType(){
        return piecetype;
    }

    public void setPieceType(PieceType pieceType){
        this.piecetype=pieceType;
    }

    @Override
    public String toString() {

      if(piecetype == PieceType.EMPTY){
        return "-";
      }

    return piecetype.toString();
   }

}
