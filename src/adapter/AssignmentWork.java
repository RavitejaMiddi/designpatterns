package adapter;

public class AssignmentWork {

    private Pen p;

    public AssignmentWork(){
    }

    public Pen getPen(){
        return p;
    }

    public void setP(Pen p){
        this.p = p;
    }
    public void writeAssignment(String str){
        p.write(str);
    }
}
