package daily_code.Day_1;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("abc");
        students.add("klm");
        students.add("xyz");
        students.add("klm");
        students.add("Yash");
        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");
        students.add("Sneha");
        students.add("Yash");
        students.add("Rohan");
        students.add("Amit");
        students.add("Neha");
        students.add("Pooja");


        System.out.println("Original Students List:");
        System.out.println(students);

        // Task 1: Search particular student

        String searchName = "abc";

        if (students.contains(searchName)) {

            System.out.println(searchName + " is found");

        } else {

            System.out.println(searchName + " is not found");
        }

        //remove duplicate name
        ArrayList<String> uniqueStudents = new ArrayList<>();
        for(String name : students){
            if(!uniqueStudents.contains(name)){
                uniqueStudents.add(name);
            }
        }
        System.out.println("after removing duplicates: ");
        System.out.println(uniqueStudents);


        // sort names alphabetically
        Collections.sort(uniqueStudents);
        System.out.println("alphabetically sorted name: ");
        System.out.println(uniqueStudents);

        //display total number of students
        System.out.println("total studnets: "+ uniqueStudents.size() );

    }
}