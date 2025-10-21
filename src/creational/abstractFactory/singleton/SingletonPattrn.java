package creational.abstractFactory.singleton;

public class SingletonPattrn {
    static private SingletonPattrn singletonInstance;

    private SingletonPattrn(){
        System.out.println("Instantiated");
    }
    //Lazy instantiation bcz object is when requested
    public static SingletonPattrn getSingletonInstance(){
        if(singletonInstance == null)
            singletonInstance = new SingletonPattrn();
        return singletonInstance;
    }

    public void display(){
        System.out.println("Displayed ......");
    }
}
