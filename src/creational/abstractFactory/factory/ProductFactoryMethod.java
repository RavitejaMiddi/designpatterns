package creational.abstractFactory.factory;

public interface ProductFactoryMethod {
    Products getProduct();
}

class ElectronicFactory implements  ProductFactoryMethod{

    @Override
    public Products getProduct() {
        return new Electronic();
    }
}

class ClothingFactory implements ProductFactoryMethod{

    @Override
    public Products getProduct() {
        return new Clothing();
    }
}