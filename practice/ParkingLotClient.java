package practice;

public class ParkingLotClient {

}

abstract class ParkingSpot {
    public int totalSpot;

    public boolean isAvailable() {
        return true;
    }
}

class SmallParking extends ParkingSpot {
    SmallParking(int size) {
        this.totalSpot = size;
    }
}

class MediumParking extends ParkingSpot {
    MediumParking(int size) {
        this.totalSpot = size;
    }
}

class Vichle {
    public String no_plate;
    public String size;
}

class MotorCycle extends Vichle {
    public MotorCycle(String no) {
        this.no_plate = no;
        this.size = "small";
    }
}

class Bike extends Vichle {
    public Bike(String no) {
        this.no_plate = no;
        this.size = "medium";
    }
}

class Car extends Vichle {
    public Car(String no) {
        this.no_plate = no;
        this.size = "large";
    }
}

class ParkingLot {

}