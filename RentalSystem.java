package testingwork;
interface Vehicle {
    void start();
    void stop();
}


interface FuelBased {
    void refuel();
}


class Car implements Vehicle, FuelBased {

    @Override
    public void start() {
        System.out.println("Car engine started.");
    }

    @Override
    public void stop() {
        System.out.println("Car engine stopped.");
    }

    @Override
    public void refuel() {
        System.out.println("Car is refueling at the station.");
    }
}


class ElectricScooter implements Vehicle {

    @Override
    public void start() {
        System.out.println("Electric scooter powered on.");
    }

    @Override
    public void stop() {
        System.out.println("Electric scooter powered off.");
    }
}


public class RentalSystem {

    public static void main(String[] args) {

        
        Car car = new Car();
        System.out.println("Car Actions:");
        car.start();
        car.refuel();
        car.stop();

        System.out.println();

        
        ElectricScooter scooter = new ElectricScooter();
        System.out.println("Electric Scooter Actions:");
        scooter.start();
        scooter.stop();
    }
}
