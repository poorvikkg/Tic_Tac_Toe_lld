package Player;
import board.PieceType;
import board.Piece;



public class PlayerFactory {
    
    private PlayerFactory(){

    }

    public static player createPlayer(PlayerType playertype,String name,PieceType piecetype){
        
        Piece piece=new Piece(piecetype);

        switch(playertype){

            case HUMAN:
                return new HumanPlayer(name,piece);
            
            case BOT:
                return new BotPlayer(name,piece);
             
            default:
                throw new IllegalArgumentException("Invalid player type bro");    
        }
        
    }
}
