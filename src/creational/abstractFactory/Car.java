package creational.abstractFactory;

public interface Car {
    void assemble();
}

class Sedan implements Car{

    @Override
    public void assemble() {
        System.out.println("Sedan car.");
    }
}

class HatchBack implements Car{

    @Override
    public void assemble() {
        System.out.println("HatchBack car.");
    }
}
