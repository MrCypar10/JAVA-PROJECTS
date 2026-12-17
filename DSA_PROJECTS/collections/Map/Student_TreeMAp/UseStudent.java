package collections.Map.Student_TreeMAp;

import java.util.Map;
import java.util.TreeMap;

public class UseStudent {
    public static void main(String[] args) {
        Map<Integer,Student> stu =new TreeMap<>();
        Student s1 = new Student(10,"Amoit",57.9);
        Student s2 = new Student(03,"Amitansh",78.39);
        Student s3 = new Student(5,"Amit",80.6);
        Student s4 = new Student(12,"Amtiy",67.81);

        stu.put(s1.getRoll(),s1);
        stu.put(s2.getRoll(),s2);
        stu.put(s3.getRoll(),s3);
        stu.put(s4.getRoll(),s4);
        for(Map.Entry<Integer,Student>s : stu.entrySet()){
        System.out.println(s.getValue());
        }
    }
}
