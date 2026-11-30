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
        for (Map.Entry<Class<? extends Entity>, Integer> entry : entitiesToSpawn.entrySet()) {
            Class<? extends Entity> entityType = entry.getKey();
            int countToSpawn = entry.getValue();

            if (countToSpawn < 0) {
                throw new IllegalArgumentException("Count to spawn must be positive, current count: %d".formatted(countToSpawn));
            }

            List<Coordinates> emptyCells = simulationMap.getEmptyCells();
            Collections.shuffle(emptyCells);

            int count = 0;
            while (count < countToSpawn) {
                Coordinates coordinates = emptyCells.get(count);
                Entity entity = create(entityType, coordinates);
                simulationMap.putEntity(coordinates, entity);
                count++;
            }
        }
    }

    private static Entity create(Class<? extends Entity> entityType, Coordinates coordinates) {
        return switch (entityType.getSimpleName()) {
            case "Herbivore" -> new Herbivore(Settings.HERBIVORE_HEALTH, Settings.HERBIVORE_SPEED, coordinates);
            case "Predator" -> new Predator(Settings.PREDATOR_HEALTH, Settings.PREDATOR_SPEED, Settings.PREDATOR_ATTACK, coordinates);
            case "Grass" -> new Grass(coordinates);
            case "Rock" -> new Rock(coordinates);
            case "Tree" -> new Tree(coordinates);
            default -> throw new IllegalArgumentException("Unsupported entity type: " + entityType);
        };
    }
}