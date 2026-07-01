package Builder;
import board.Board;

public class BoardBuilder {
    
    private int size;

    public BoardBuilder(){
        size=3;//ininttailly all are 3 na
    }

    public BoardBuilder setSize(int size){
        this.size=size;
        return this;
    }

    public Board build(){
       return new Board(size);
    }
}
