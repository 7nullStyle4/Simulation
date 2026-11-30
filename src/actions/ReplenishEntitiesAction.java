package actions;

import elements.SimulationMap;
import entities.*;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ReplenishEntitiesAction implements Action {
    private final EntitySpawner entitySpawner = new EntitySpawner();

    @Override
    public void execute(SimulationMap simulationMap) {
        Map<Class<? extends Entity>, Integer> entitiesToReplenish = new HashMap<>(Map.of(
                Herbivore.class, 8,
                Predator.class, 5,
                Grass.class, 15
        ));

        Iterator<Map.Entry<Class<? extends Entity>, Integer>> iterator = entitiesToReplenish.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Class<? extends Entity>, Integer> entry = iterator.next();
            Class<? extends Entity> entityToSpawn = entry.getKey();
            int countToSpawn = entry.getValue();

            long currentCount = simulationMap.getEntities().values().stream().filter(entityToSpawn::isInstance).count();
            if (currentCount >= countToSpawn) {
                iterator.remove();
            }
        }

        entitySpawner.spawn(simulationMap, entitiesToReplenish);
    }
}