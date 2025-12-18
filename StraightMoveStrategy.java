public class StraightMoveStrategy implements  MoveStrategy{
    public  boolean canMove(int fr,int fc,int tr,int tc,ChessBoard board,Color color){
        if(fr!=tr && fc!=tc) return  false;
        int rowStep=Integer.compare(tr,fc);
        int colStep=Integer.compare(tc,fc);
        int r= fr+rowStep;
        int c=fc+colStep;
        while(r!=tr && c!=tc){
            if(!board.getCell(r,c).isEmpty()){
                return false;
            }
            r+=rowStep;
            c+=colStep;
        }
        return  true;

    }
}
