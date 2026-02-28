package MobilePhoneBatteryControl;

class MobilePhone {

    // Private data member (Encapsulation)
    private int batteryLevel;

    // Constructor
    public MobilePhone(int initialBattery) {
        if (initialBattery >= 0 && initialBattery <= 100) {
            this.batteryLevel = initialBattery;
        } else {
            this.batteryLevel = 0;
        }
    }

    // Method to charge battery
    public void chargeBattery(int amount) {
        batteryLevel += amount;

        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
    }

    // Method to use battery
    public void useBattery(int amount) {
        batteryLevel -= amount;

        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
    }

    // Method to display battery level
    public void displayBatteryLevel() {
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
}

