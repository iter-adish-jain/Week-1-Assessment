package Task3;

public class MobilePhone {

    private int batteryLevel;

    // Constructor
    public MobilePhone(int initialBattery) {
        this.batteryLevel = initialBattery;
    }

    // Method to charge battery
    public void chargeBattery(int amount) {
        batteryLevel += amount;

        if (batteryLevel > 100) {
            batteryLevel = 100;   // Battery cannot exceed 100%
        }
    }

    // Method to use battery
    public void useBattery(int amount) {
        batteryLevel -= amount;

        if (batteryLevel < 0) {
            batteryLevel = 0;     // Battery cannot go below 0%
        }
    }

    // Method to display battery level
    public void displayBatteryLevel() {
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
}
