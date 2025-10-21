package creational.abstractFactory.factory;

//client class(user)
class Client{
    private Vehicle vehicle;

//    public Client(int type){
//        if(type ==2 )
//            vehicle = new TwoWheeler();
//        else if(type==3)
//            vehicle = new ThreeWheeler();
//        else
//            vehicle = null;
//    }

    public Client(VehicleFactory vehicleFactory){
        vehicle = vehicleFactory.createVehicle();
    }

    public Vehicle getVehicle(){
        return vehicle;
    }

    public void cleanUp(){
        if(vehicle != null)
            vehicle = null;
    }

}


class ProductClient{
    private Products products;


    public ProductClient(ProductFactoryMethod productFactoryMethod){
        products = productFactoryMethod.getProduct();
    }

    public Products getProducts(){
        return products;
    }
}
public class Main {
    public static void main(String[] args) {
//        Client client = new Client(2);
//        Vehicle vehicle = client.getVehicle();
//        vehicle.printVehicle();
//
//
//        Client client1 = new Client(3);
//        Vehicle vehicle1 = client1.getVehicle();
//        vehicle1.printVehicle();
//
//        VehicleFactory twoWheelerFactory = new TwoWheelerFactory();
//        Client client = new Client(twoWheelerFactory);
//        Vehicle vehicle = client.getVehicle();
//        vehicle.printVehicle();

          ProductFactoryMethod productFactoryMethod = new ElectronicFactory();
          ProductClient electronic = new ProductClient(productFactoryMethod);
          Products products = electronic.getProducts();
          products.printProduct();


    }
}
