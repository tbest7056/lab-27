public class Main {
    public static void main(String[] args) {
        Quadcopter craft1 = new Quadcopter("robot x", 18.2);
        CargoRover rover1 = new CargoRover("hauler robot", 35.0);
        System.out.println("checking energy safety ...");
        Quadcopter craft2 = new Quadcopter("StormChase", 26.5, -15);
        System.out.println();
        System.out.println("testing the power ...");
        craft1.boostPower(20);
        System.out.println();
        System.out.println("=== FINAL DATA ===");
        craft1.showSpecs();
        System.out.println();
        craft2.showSpecs();
        System.out.println();
        rover1.showSpecs();
    }
}
class Quadcopter {
    String modelName;
    double flightDist;
    int energyLevel;
    Quadcopter(String nameInput, double distInput, int energyInput) {
        modelName = nameInput;
        flightDist = distInput;
        if (energyInput < 0) {
            System.out.println(" cannot be negative! Setting to 0.");
            energyLevel = 0;
        } else { energyLevel = energyInput;
        }
    }
    Quadcopter(String nameInput, double distInput) {
        modelName = nameInput;
        flightDist = distInput;
        energyLevel = 100;
    }
    void boostPower(int amount) {
        energyLevel = energyLevel + amount;
        if (energyLevel > 100) {
            energyLevel = 100;
        } System.out.println("  " + modelName + " power is now: " + energyLevel + "%");
    }
    void showSpecs() {
        System.out.println("Copter: " + modelName + " | Dist: " + flightDist + "km | Power: " + energyLevel + "%");
    }
}
class CargoRover {
    String unitID;
    double maxLoad;
    String currentTask;
    CargoRover(String idInput, double loadInput, String taskInput) {
        unitID = idInput;
        maxLoad = loadInput;
        if (taskInput == null || taskInput.equals("")) { currentTask = "pending";
        } else { currentTask = taskInput;
        }
    }
    CargoRover(String idInput, double loadInput) {
        unitID = idInput;
        maxLoad = loadInput;
        currentTask = "Ready";
    }
    void showSpecs() { System.out.println("rover: " + unitID + " | Max load: " + maxLoad + "kg | task: " + currentTask);
    }
}