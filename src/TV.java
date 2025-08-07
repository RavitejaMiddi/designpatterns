
//so here we use inheritance parent child relation .in projector interface we declared some classes
// that are generic to all type of televisions so any one the televisions can use these interface
// and they can implement in their own way based on their type. so from these we can clearly understand
// that there is a inheritance is being used. like parent and child .

public class TV extends HomeTheatre implements Projector  {

    //encapsulation - so by making attributes/variables of a class as private we are
    // making that these variables are only accessible within this class no
    // other class can access these variables directly, but they can access by using these class methods.
    private int Id;
    private String name;


    public TV(){}

    public void turnOn(){
        System.out.println("Tv is turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is turned off");
    }

    @Override
    public void changeChannels(int number) {
        System.out.println("Channel changed to : " + number);
    }


    //compile time polymorphism - so we have two methods with same name but which method to call
    // is decided at compile time the difference is method parameters.
    public void turnOn(String name){
        this.name =name;
        System.out.println(name + "  tv is turned on");
    }

    //this method returns the method variable values , these values are alive during object lifetime when
    //object lifetime is over then these are vanished.
    public void show(){
        System.out.println(this.name);
    }

    @Override
    public void playSong() {
        System.out.println("Home theatre sound...");
    }

    @Override
    public void connectBluetooth() {
        System.out.println("Bluetooth connected");
    }
}
