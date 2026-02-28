package MobilePhoneBatteryControl;


// Main Class
public class MobilePhoneBatteryControl {

    public static void main(String[] args) {

        // Hardcoded Data
        MobilePhone phone = new MobilePhone(50);

        phone.chargeBattery(30);   // 50 + 30 = 80
        phone.useBattery(20);      // 80 - 20 = 60

        phone.displayBatteryLevel();
    }
}