package java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
interface interf{
    public int add(int a, int b);
}
class Person implements Comparable<Person>{
    String name;
    int age;
    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Person o) {
        return this.age - o.age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
public class EvenNumber {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);
        List<Integer> evenList = list.stream().filter( l -> l % 2 == 0 ).collect(Collectors.toList());
        System.out.println(evenList);

        interf i = Integer::sum;
        int result = i.add(10,20);
        System.out.println(result);
        List<Person> people = new ArrayList<>();
        people.add(new Person("sandeep",15));
        people.add(new Person("sipun",55));
        people.add(new Person("developer",22));
        System.out.println(people);
        Collections.sort(people);
        System.out.println(people);


    }



}
