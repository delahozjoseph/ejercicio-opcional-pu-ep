package problema6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CellTest {
    private static final double HAPPENS = 0.0;

    private RandomNumbersStub random;
    private Cell cell;

    @BeforeEach
    void setUp() {
        random = new RandomNumbersStub();
        cell = new Cell(random);
    }

    private void growTree() {
        random.setGrowth(HAPPENS);
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void newCell() {
        assertEquals(State.EMPTY, new Cell().getState());
    }

    @Test
    void emptyCellWithGrowth() {
        random.setGrowth(HAPPENS);
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void emptyCellWithoutGrowth() {
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void emptyCellWithBurningNeighbour() {
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void treeWithBurningNeighbour() {
        growTree();
        cell.step(true);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void treeWithSpontaneousBurn() {
        growTree();
        random.setBurn(HAPPENS);
        cell.step(false);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void treeWithoutBurn() {
        growTree();
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void burningCell() {
        growTree();
        cell.step(true);
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
    }
}
