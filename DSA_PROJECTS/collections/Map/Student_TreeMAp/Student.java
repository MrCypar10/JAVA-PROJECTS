package collections.Map.Student_TreeMAp;

public class Student {
    private int roll;
    private String name;
    private double per;

    public Student(int roll, String name, double per) {
        this.roll = roll;
        this.name = name;
        this.per = per;
    }

    public int getRoll() {
        return roll;
    }

    @Override
    public String toString() {
        return "Student : " +"Roll = " + roll +", Name = " + name + ", per = " + per;
    }
}
