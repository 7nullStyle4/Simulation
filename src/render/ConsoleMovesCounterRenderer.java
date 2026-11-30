package render;

import elements.MoveCounter;

public class ConsoleMovesCounterRenderer implements MovesCounterRenderer {

    @Override
    public void printCount(MoveCounter moveCounter) {
        System.out.printf("Moves: %d", moveCounter.getCount());
    }
}
