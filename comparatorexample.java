import java.util.*;

class Student{
    String name;
    int marks;

    Student ( String name, int marks){
        this.name=name;
        this.marks=marks;
    }

    @Override 
    public String toString(){
        return name + "(" + marks + ")";
    }
}

public class comparatorexample {
    public static void main(String[] args) {
        //create list
        List<Student> list = new ArrayList<>();
        list.add(new Student("Ravi", 78));
        list.add(new Student("Appu", 34));
        list.add(new Student("Sampath", 89));

        //1. sort by marks in descending
        list.sort(Comparator.comparing((Student s) -> s.name).reversed());
        System.out.println(list);
    }
}
