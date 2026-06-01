package comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(15,"sandeep"));
        list.add(new Student(12,"Bhakti"));
        list.add(new Student(11,"Rahul"));
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
    }
}
