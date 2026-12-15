package problema6;

public class Cell {
    private static final double PBURN = 0.00006;
    private static final double PGROWTH = 0.01;

    private final RandomNumbers random;
    private State state = State.EMPTY;

    public Cell() {
        this(new JavaRandomNumbers());
    }

    Cell(RandomNumbers random) {
        this.random = random;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasBurningNeighbour) {
        if (state == State.BURNING) {
            state = State.EMPTY;
        } else if (state == State.TREE) {
            if (hasBurningNeighbour || random.nextBurn() < PBURN) {
                state = State.BURNING;
            }
        } else {
            if (random.nextGrowth() < PGROWTH) {
                state = State.TREE;
            }
        }
    }
}
