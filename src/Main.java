import elements.Simulation;
import elements.SimulationMap;

public class Main {
    public static void main(String[] args) {
        SimulationMap simulationMap = new SimulationMap(20, 20);
        Simulation simulation = new Simulation(simulationMap);

        simulation.startSimulation();
    }
}