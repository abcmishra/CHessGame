class Knight extends ChessPiece {
    public Knight(Color color) {
        super(color, new KnightMoveStrategy());
    }
}