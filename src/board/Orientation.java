package board;

public enum Orientation {
    V(1, 0),
    H(0, 1);

    private final int rowStep;
    private final int colStep;

    Orientation(int rowStep, int colStep) {
        this.rowStep = rowStep;
        this.colStep = colStep;
    }

    public int getRowStep() {
        return rowStep;
    }

    public int getColStep() {
        return colStep;
    }
}
