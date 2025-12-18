class Queen extends ChessPiece {
    public Queen(Color color) {
        super(color, new CompositeMoveStrategy(
                new StraightMoveStrategy(),
                new DiagonalMoveStrategy()
        ));
    }
}