package creational.abstractFactory.singleton;

public class Main {
    public static void main(String[] args) {

        var instance = SingletonPattrn.getSingletonInstance();
        instance.display();

    }
}
