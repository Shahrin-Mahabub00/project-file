class Vehicle {
int power; 
int seats; 
Vehicle(int power, int seats) {
    this.power = power;
    this.seats = seats;
    }
	

    int getPassengers() {
    return seats; 
    }
}


class Car extends Vehicle {
    Car(int power, int seats) {
    super(power, seats);
    }
    double calculateSpeed() {
    return power * 0.2; 
    }
}
class Bus extends Vehicle {
    Bus(int power, int seats) {
    super(power, seats);
    }
    double calculateSpeed() {
    return power * 0.3; 
    }
}
public class Main {
    public static void main(String[] args) {
    Car car = new Car(200, 5);
    Bus bus = new Bus(300, 40); 
    double carSpeed = car.calculateSpeed();
    double busSpeed = bus.calculateSpeed();
    System.out.println("Car speed: " + carSpeed + " km/h");
    System.out.println("Bus speed: " + busSpeed + " km/h");
    if (carSpeed > busSpeed) {
    System.out.println("The car is faster.");
    } else if (busSpeed > carSpeed) {
    System.out.println("The bus is faster.");
    } else {
    System.out.println("Both vehicles have the same speed.");
    }
    }
}