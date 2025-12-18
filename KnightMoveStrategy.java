import java.awt.*;

public class KnightMoveStrategy implements  MoveStrategy{
    public  boolean canMove(int fr, int fc, int tr, int tc, ChessBoard board, Color  color){
        int dr=Math.abs(fr-tr);
        int dc=Math.abs(fc-tc);
        return  (dr==2 && dc==1)||(dr==1 && dc==2);
    }
}