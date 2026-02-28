package Task4;

public class Machine {

    // Static variable to count machines
    private static int machineCount = 0;

    // Non-static data members
    private int machineId;
    private String machineType;

    // Static Initializer Block
    static {
        System.out.println("Factory Monitoring System Started");
    }

    // Instance Initializer Block
    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;   // Increment count
    }

    // Non-static method to display details
    public void displayMachine() {
        System.out.println(machineId + " " + machineType);
    }

    // Static method to get total count
    public static int getMachineCount() {
        return machineCount;
    }
}