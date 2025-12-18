public class ChessPieceFactory {
    public static ChessPiece createPiece(PieceType type,Color color){
    switch (type){
        case KING: return new King(color);
        case QUEEN: return new Queen(color);
        case KNIGHT: return new Knight(color);
        case ROOK: return new Rook(color);
        case BISHOP: return new Bishop(color);
        default:throw  new IllegalArgumentException("Invalid Piece");
    }
    }
}
