package actions;

import elements.Coordinates;
import elements.SimulationMap;
import entities.*;
import settings.Settings;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class EntitySpawner {

    public void spawn(SimulationMap simulationMap, Map<Class<? extends Entity>, Integer> entitiesToSpawn) {
        if (entitiesToSpawn.isEmpty()) {
            return;
        }

        for (Map.Entry<Class<? extends Entity>, Integer> entry : entitiesToSpawn.entrySet()) {
            Class<? extends Entity> entityType = entry.getKey();
            int countToSpawn = entry.getValue();

            if (countToSpawn < 0) {
                throw new RuntimeException("Count to spawn must be positive, current count: %d".formatted(countToSpawn));
            }

            List<Coordinates> emptyCells = simulationMap.getEmptyCells();
            Collections.shuffle(emptyCells);

            int count = 0;
            while (count < countToSpawn) {
                Coordinates coordinates = emptyCells.get(count);
                Entity entity = EntityFactory.create(entityType, coordinates);
                simulationMap.putEntity(coordinates, entity);
                count++;
            }
        }
    }
}