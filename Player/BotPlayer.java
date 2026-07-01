package Player;
import java.util.Random;
import java.util.List;
import board.Board;
import board.Position;
import board.Piece;


public class BotPlayer extends player{
    private Random random;

    public BotPlayer(String name,Piece piece){
        super(piece,name);
        this.random = new Random();
    }

    
    
    @Override
    public Position makeMove(Board board){
        
        List<Position> availableMoves = board.getAvailableMoves();
        if(availableMoves.isEmpty()) return null;
        int index = random.nextInt(availableMoves.size());

        return availableMoves.get(index);
    }
}
