class Bishop extends ChessPiece {
    public Bishop(Color color) {
        super(color, new DiagonalMoveStrategy());
    }
}