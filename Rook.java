class Rook extends ChessPiece {
    public Rook(Color color) {
        super(color, new StraightMoveStrategy());
    }
}