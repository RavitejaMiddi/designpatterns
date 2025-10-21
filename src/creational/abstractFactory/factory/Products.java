package creational.abstractFactory.factory;

public interface Products {

    public void printProduct();
}

class Electronic implements Products{

    @Override
    public void printProduct() {
        System.out.println("Electronic gadgets  Category...");
    }
}

class Clothing implements Products{

    @Override
    public void printProduct() {
        System.out.println("Clothing Category...");
    }
}