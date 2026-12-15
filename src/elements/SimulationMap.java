package elements;

import entities.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimulationMap {
    private final int height;
    private final int width;
    private final Map<Coordinates, Entity> simulationMap = new HashMap<>();

    public SimulationMap(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public Entity getEntity(Coordinates coordinates) {
        validate(coordinates);
        return simulationMap.get(coordinates);
    }

    public Map<Coordinates, Entity> getEntities() {
        return new HashMap<>(simulationMap);
    }

    public Map<Coordinates, Entity> getEntitiesByType(Class<? extends Entity> entityType) {
        Map<Coordinates, Entity> specifiedEntities = new HashMap<>();

        for (Map.Entry<Coordinates, Entity> entry: simulationMap.entrySet()) {
            if (entityType.isInstance(entry.getValue())) {
                specifiedEntities.put(entry.getKey(), entry.getValue());
            }
        }

        return specifiedEntities;
    }

    public void putEntity(Coordinates coordinates, Entity entity) {
        validate(coordinates);
        entity.setCoordinates(coordinates);
        simulationMap.put(coordinates, entity);
    }

    public void removeEntity(Coordinates coordinates) {
        validate(coordinates);
        simulationMap.remove(coordinates);
    }

    public void moveEntity(Coordinates from, Coordinates to) {
        validate(to);
        Entity entity = getEntity(from);
        removeEntity(from);
        putEntity(to, entity);
    }

    public List<Coordinates> getEmptyCells() {
        List<Coordinates> emptyCell = new ArrayList<>();

        for (int y = 1; y <= height; y++) {
            for (int x = 1; x <= width; x++) {
                Coordinates coordinates = new Coordinates(x, y);
                if (!simulationMap.containsKey(coordinates)) {
                    emptyCell.add(coordinates);
                }
            }
        }

        return emptyCell;
    }

    public boolean isCellEmpty(Coordinates coordinates) {
        validate(coordinates);
        return !simulationMap.containsKey(coordinates);
    }

    private void validate(Coordinates coordinates) {
        if(coordinates.x() < 1 || coordinates.x() > width || coordinates.y() < 1 || coordinates.y() > height) {
            throw new RuntimeException("Invalid coordinates: %d %d".formatted(coordinates.x(), coordinates.y()));
        };
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
