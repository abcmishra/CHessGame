public class Cell {
    int row;
    int col;
    ChessPiece piece;

    boolean isEmpty(){
        return piece==null;
    }
}
