import java.awt.*;

abstract class ChessPiece {
    protected Color color;
    protected MoveStrategy moveStrategy;
    public ChessPiece(Color color,MoveStrategy moveStrategy){
      this.color=color;
      this.moveStrategy=moveStrategy;
    }
    public boolean canMove(int fr,int fc, int tr, int tc,ChessBoard board){
        return  moveStrategy.canMove(fr,fc,tr,tc,board,color);

    }
}

