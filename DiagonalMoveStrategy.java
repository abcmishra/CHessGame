import java.awt.*;

public class DiagonalMoveStrategy implements MoveStrategy{
    public  boolean canMove(int fr, int fc, int tr, int tc, ChessBoard board, Color color){
      if(Math.abs(fr-tr)!=Math.abs(fc-tc)) return false;
      int rowStep=tr>fr?1:-1;
      int colStep=tc>fc?1:-1;

      int r = fr+rowStep;
      int c = fc+colStep;
      while(r!=tr){
          if(!board.getCell(r,c).isEmpty()) return false;
          r+=rowStep;
          c+=colStep;
      }
      return true;
    }
}
