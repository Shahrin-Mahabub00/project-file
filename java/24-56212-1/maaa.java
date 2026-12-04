class Vehicle {
int power; 
int seats;
vehicle(int power, int seats){
	this.power = power;
    this.seats = seats;
}
int getPassengers() {
	return seats;
}
}
class car extends vehicle{
	car(int power, int seats){
super(power, seats);
}