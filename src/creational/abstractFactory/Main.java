package creational.abstractFactory;

public class Main {
    public static void main(String[] args) {

        NorthAmericaFactory northAmericaFactory = new NorthAmericaFactory();
        Car carNorthAmerica = northAmericaFactory.createCar();
        CarSpecification specNorth = northAmericaFactory.createSpecification();
        carNorthAmerica.assemble();;
        specNorth.display();

        System.out.println("======");
        EuropeCarFactory factory = new EuropeCarFactory();
        Car europeCar = factory.createCar();
        CarSpecification carSpecificationEurope = factory.createSpecification();
        europeCar.assemble();
        carSpecificationEurope.display();;

    }
}
