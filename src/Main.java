//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Object creation , by using these object we can access invoke class methods - like its behaviour.
        TV tv = new TV();
        tv.turnOn();

        tv.turnOn("samsung");

        tv.show();


        tv.turnOff();
        tv.changeChannels(432);



        // run time polymorphism -- so here the parent class referring to child class and which
        // class to invoke is decided at runtime so this is called run time polymorphism.
        Projector tv2 = new TV();

        tv2.turnOn();
        tv2.changeChannels(7890);
        tv2.turnOff();


        //abstraction
        tv.connectBluetooth();
        tv.playSong();
    }
}