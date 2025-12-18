import java.awt.*;

public class KingMoveStrategy implements MoveStrategy{
    public boolean canMove(int fr, int fc, int tr, int tc, ChessBoard board, Color color){
        return Math.abs(fr-tr)<=1 && Math.abs(fc-tc)<=1;

    }
}
