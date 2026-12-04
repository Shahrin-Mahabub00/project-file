class Vehicle {
    int power;
    int numSeats;

    public Vehicle(int power, int numSeats) {
        this.power = power;
        this.numSeats = numSeats;
    }

    public double getSpeed() {
        return 0.0;
    }

    public int getNumPassengers() {
        return numSeats;
    }
}

class Car extends Vehicle {

    public Car(int power, int numSeats) {
        super(power, numSeats);
    }

    
    public double getSpeed() {
        return 0.2 * power;
    }
}

class Bus extends Vehicle {

    public Bus(int power, int numSeats) {
        super(power, numSeats);
    }

    @Override
    public double getSpeed() {
        return 0.3 * power;
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car(100, 4);
        Bus bus = new Bus(200, 40);

        double carSpeed = car.getSpeed();
        double busSpeed = bus.getSpeed();

        System.out.println("Car Speed: " + carSpeed + " km/h");
        System.out.println("Bus Speed: " + busSpeed + " km/h");

        if (carSpeed > busSpeed) {
            System.out.println("Car has more speed than Bus.");
        } else if (busSpeed > carSpeed) {
            System.out.println("Bus has more speed than Car.");
        } else {
            System.out.println("Both vehicles have the same speed.");
        }
    }
}