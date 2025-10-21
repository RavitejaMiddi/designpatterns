package adapter.v2;

//Target Interface that out client calls
interface Printer{
    void print();
}

//Adapter class that bridges gap between target and (incompatible) class
class PrinterAdapter implements Printer{
    //we are using composition instead of inheritance
    private LegacyPrinter legacyPrinter = new LegacyPrinter();

    @Override
    public void print() {
        legacyPrinter.printDocument();
    }
}

//legacy class which has the code that our client requires.
class LegacyPrinter{
    void printDocument(){
        System.out.println("Legacy printer is printing the document..");
    }
}



//Client code
public class Main {
    public static void clientCode(Printer printer){
        printer.print();
    }

    public static void main(String[] args) {
        PrinterAdapter adapter = new PrinterAdapter();
        clientCode(adapter);

    }
}
