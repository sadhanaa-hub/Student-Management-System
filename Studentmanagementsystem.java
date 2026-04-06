package files;

import java.util.ArrayList;

public class StudentManagementSystem {

    public static void main(String[] args) {

        // Creating student objects
        Students st1 = new Students("Sadhanaa", 13, "ECE");
        Students st2 = new Students("Kaavya", 18, "CSE");
        Students st3 = new Students("Jeeva", 24, "CSE");

        // Storing in ArrayList
        ArrayList<Students> list = new ArrayList<>();
        list.add(st1);
        list.add(st2);
        list.add(st3);

        // Display students
        System.out.println("Student Records:");
        for (Students s : list) {
            System.out.println(s);
        }
    }
}

// Student class
class Students {

    private String name;
    private int roll;
    private String department;

    // Constructor
    public Students(String name, int roll, String department) {
        this.name = name;
        this.roll = roll;
        this.department = department;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getRoll() {
        return roll;
    }

    public String getDepartment() {
        return department;
    }

    // toString method
    @Override
    public String toString() {
        return "Name: " + name + ", Roll: " + roll + ", Dept: " + department;
    }
}