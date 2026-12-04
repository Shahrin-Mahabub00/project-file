package u1;

import u2.Vehicle;
import u2.Electric;
import u2.Autonomous;

public class ElectricCar extends Vehicle implements Electric, Autonomous {
    
    public void start() {
        System.out.println("ElectricCar is starting. Time recorded.");
    }

    
    public void stop() {
        System.out.println("ElectricCar is stopping. Time recorded.");
    }

    
    public void chargeBattery() {
        System.out.println("Charging the ElectricCar's battery...");
    }

    
    public void enableAutoPilot() {
        System.out.println("Autonomous mode enabled. Driving hands-free!");
    }
}

package u3;

import u1.ElectricCar;

public class Main {
    public static void main(String[] args) {
        ElectricCar myCar = new ElectricCar();

        myCar.start();
        myCar.chargeBattery();
        myCar.enableAutoPilot();
        myCar.stop();
    }
}