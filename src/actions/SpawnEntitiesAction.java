package actions;

import elements.SimulationMap;
import entities.*;

import java.util.*;

public class SpawnEntitiesAction implements Action {
    private final EntitySpawner entitySpawner = new EntitySpawner();

    @Override
    public void execute(SimulationMap simulationMap) {
        Map<Class<? extends Entity>, Integer> entitiesToSpawn = new HashMap<>(Map.of(
                Herbivore.class, 8,
                Predator.class, 5,
                Grass.class, 15,
                Tree.class, 10,
                Rock.class, 10
        ));

        entitySpawner.spawn(simulationMap, entitiesToSpawn);
    }
}

