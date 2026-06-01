package oop.encapsulation;

class Student{
    private int rollNo;
    private String name;

    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }
    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {
        Student student = new Student();
        student.setRollNo(41);
        student.setName("Sandeep");
        System.out.println(student.getRollNo());
        System.out.println(student.getName());
    }
}
