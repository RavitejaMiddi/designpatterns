package creational.abstractFactory;

public  abstract class CarFactory {
    abstract Car createCar();
    abstract CarSpecification createSpecification();
}

class EuropeCarFactory extends CarFactory{

    @Override
    Car createCar() {
        return new HatchBack();
    }

    @Override
    CarSpecification createSpecification() {
        return new EuropeSpec();
    }
}
class NorthAmericaFactory extends CarFactory{

    @Override
    Car createCar() {
        return new Sedan();
    }

    @Override
    CarSpecification createSpecification() {
        return new NorthAmericaSpec();
    }
}