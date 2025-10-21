package creational.abstractFactory.factory;

public interface VehicleFactory {

    Vehicle createVehicle();
}

class TwoWheelerFactory implements VehicleFactory{

    @Override
    public Vehicle createVehicle() {
        return new TwoWheeler();
    }
}

class ThreeWheelerFactory implements VehicleFactory{

    @Override
    public Vehicle createVehicle() {
        return new ThreeWheeler();
    }
}