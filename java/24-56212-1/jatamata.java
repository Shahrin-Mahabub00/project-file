class Vehicle {
int power; 
int seats; 

    
Vehicle(int power, int seats) {
        this.power = power;
        this.seats = seats;
}

    
    int getPassengers() {
        return seats; // Number of passengers equals the number of seats
    }
}

// Subclass Car inheriting from Vehicle
class Car extends Vehicle {
    Car(int power, int seats) {
        super(power, seats);
    }

    // Method to calculate the speed of the car
    double calculateSpeed() {
        return power * 0.2; // Speed = 20% of power
    }
}

// Subclass Bus inheriting from Vehicle
class Bus extends Vehicle {
    Bus(int power, int seats) {
        super(power, seats);
    }

    // Method to calculate the speed of the bus
    double calculateSpeed() {
        return power * 0.3; // Speed = 30% of power
    }
}

// Main class to test the program
public class Main {
    public static void main(String[] args) {
        // Create a Car object
        Car car = new Car(200, 5); // Power = 200, Seats = 5

        // Create a Bus object
        Bus bus = new Bus(300, 40); // Power = 300, Seats = 40

        // Calculate speeds
        double carSpeed = car.calculateSpeed();
        double busSpeed = bus.calculateSpeed();

        // Print the speeds
        System.out.println("Car speed: " + carSpeed + " km/h");
        System.out.println("Bus speed: " + busSpeed + " km/h");

        // Compare the speeds
        if (carSpeed > busSpeed) {
            System.out.println("The car is faster.");
        } else if (busSpeed > carSpeed) {
            System.out.println("The bus is faster.");
        } else {
            System.out.println("Both vehicles have the same speed.");
        }
    }
}