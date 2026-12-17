package collections.Set;
import java.util.*;

public class Example1 {
    public static void main(String[] args) {

        Set<Integer> myList = new HashSet<>();
        myList.add(5);
        myList.add(15);
        myList.add(35);
        myList.add(25);
        myList.add(15);
        myList.add(55);
        myList.add(25);

        System.out.println("Total Elements : "+myList.size());
        System.out.println(myList);
    }
}
