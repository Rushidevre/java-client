package qns4;

import java.util.*;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class AgeComparator implements Comparator<Student> {

    public int compare(Student s1, Student s2) {
        return s1.age - s2.age;
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Rushi", 20));
        list.add(new Student("xyz", 18));
        list.add(new Student("lmno", 22));

        Collections.sort(list, new AgeComparator());

        for (Student s : list) {
            System.out.println(s.name + " " + s.age);
        }
    }
}