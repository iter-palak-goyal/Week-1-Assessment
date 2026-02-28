package SmartFactoryMachineMonitoringSystem;



// Main Class
public class SmartFactoryMachineMonitoringSystem {

    public static void main(String[] args) {

        // Hardcoded Data
        Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        m1.displayMachineDetails();
        m2.displayMachineDetails();

        System.out.println("Total Machines: " + Machine.getMachineCount());
    }
}
