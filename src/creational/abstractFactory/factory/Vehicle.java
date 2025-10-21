package creational.abstractFactory.factory;

abstract public class Vehicle {
        public abstract void printVehicle();
}

class TwoWheeler extends Vehicle{

    @Override
    public void printVehicle() {
        System.out.println("Two wheeler vehicle");
    }
}

class ThreeWheeler extends Vehicle{

    @Override
    public void printVehicle() {
        System.out.println("Three Wheeler Vehicle");
    }
}