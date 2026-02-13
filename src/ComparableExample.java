//import java.util.ArrayList;
//import java.util.List;
//
//class Student implements Comparable<Student>{
//    String name;
//    int marks;
//    Student(String name, int marks){
//        this.name = name;
//        this.marks = marks;
//    }
//
//    @Override
//    public int compareTo(Student o) {
//        return Integer.compare(o.marks, this.marks);
//    }
//
//    @Override
//    public String toString() {
//        return name + ": " + marks;
//    }
//}
//public class ComparableExample {
//    public static void main(String[] args) {
//        List<Student> list = new ArrayList<>();
//        list.add(new Student("Charlie", 3));
//        list.add(new Student("Mahruf", 4));
//        list.add(new Student("Parth", 5));
//        list.sort(null);
//        System.out.println(list);
//    }
//}
