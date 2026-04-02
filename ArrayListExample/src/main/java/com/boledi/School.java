package com.boledi;

import java.util.ArrayList;

public class School {
    public static void main(String[] args){
        ArrayList<Student> studentArrayList = new ArrayList<Student>();
        Student s1 = new Student("Boledi", 22);
        studentArrayList.add(s1);
        Student s2 = new Student("Sihle", 25);
        studentArrayList.add(s2);
        Student s3 = new Student("Billy", 24);
        studentArrayList.add(s3);

        if(studentArrayList.remove(s1)){
            System.out.println("Boledi has been removed");
        };
        for (Student s: studentArrayList){
            System.out.println(s.getName() + " " + s.getRollNumber());
        }
    }
}
