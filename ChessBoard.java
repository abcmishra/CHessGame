public class ChessBoard {
    private Cell[][] board = new Cell[8][8];
    public ChessBoard(){
        for(int i=0;i<8;i++){
            for (int j=0;j<8;j++){
                board[i][j]= new Cell(i,j);
            }
        }
    public Cell getCell(int row,int col){
            return board[row][col];
        }
    }

}
