public interface MoveStrategy {
    boolean canMove(int fromRow,int fromCol,int toRow,int toCol,ChessBoard board,Color color);
}
