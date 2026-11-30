package elements;

import actions.*;
import render.ConsoleMapRenderer;
import render.ConsoleMovesCounterRenderer;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private final SimulationMap simulationMap;
    private final MoveCounter moveCounter = new MoveCounter();
    private final ConsoleMovesCounterRenderer consoleMovesCounterRenderer = new ConsoleMovesCounterRenderer();
    private final ConsoleMapRenderer consoleMapRenderer = new ConsoleMapRenderer();
    private final List<Action> initActions = new ArrayList<>();
    private final List<Action> turnActions = new ArrayList<>();
    private volatile boolean isRunning = false;

    public Simulation(SimulationMap simulationMap) {
        this.simulationMap = simulationMap;
        createActions();
        executeActions(initActions);
    }

    public void startSimulation() {
        if (isRunning) {
            return;
        }

        isRunning = true;
        new Thread(() -> {
            while (isRunning) {
                nextTurn();
                sleep();
                if (isNotRunning()) {
                    return;
                }
            }
        }).start();
    }

    public void pauseSimulation() {
        if (!isRunning) {
            return;
        }

        isRunning = false;
    }

    public void exitSimulation() {
        isRunning = false;
    }

    public boolean isNotRunning() {
        return !isRunning;
    }

    private void nextTurn() {
        consoleMapRenderer.render(simulationMap);
        executeActions(turnActions);
        moveCounter.increaseCount();
        consoleMovesCounterRenderer.printCount(moveCounter);
    }

    private void executeActions(List<Action> actions) {
        for(Action action : actions) {
            action.execute(simulationMap);
        }
    }

    private void sleep() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void createActions() {
        initActions.add(new SpawnEntitiesAction());

        turnActions.add(new MoveCreaturesAction());
        turnActions.add(new RemoveDeadCreatureAction());
        turnActions.add(new ReplenishEntitiesAction());
    }
}