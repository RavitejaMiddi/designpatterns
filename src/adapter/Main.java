package adapter;

public class Main {
    public static void main(String[] args) {
        Pen p = new PenAdapter();
        AssignmentWork assignmentWork = new AssignmentWork();
        assignmentWork.setP(p);
        assignmentWork.writeAssignment("Im writing assignment...");
    }



}
