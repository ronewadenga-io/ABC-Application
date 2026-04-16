/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmangementapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class StudentMangementApp {




  
 public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        system.showMainMenu();
    }
}

class Student {
    private final int id;
    private final String name;
    private final int age;
    private final String email;
    private final String course;

    public Student(int id, String name, int age, String email, String course) {
        this.id = id;//refer to the class field
        this.name = name;//name refers to the parameter
        this.age = age;
        this.email = email;
        this.course = course;
    }

    public int getId() { return id; }//calls getld method to return id
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
}

class StudentManagementSystem {
    private final List<Student> students; //a list that store student objects
    private final Scanner scanner;

    public StudentManagementSystem() {
        students = new ArrayList<>();//creates an empty arraylist to store student
         scanner = new Scanner(System.in);
    }

    public void showMainMenu() {
        System.out.println("\n STUDENT MANAGEMENT APPLICATION ");
        System.out.println("*********************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        if (scanner.nextLine().equals("1")) {
            showMenu();
        } else {
            exitApplication();
        }
    }

    private void showMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new student");
        System.out.println("(2) Search for a student");
        System.out.println("(3) Delete a student");
        System.out.println("(4) Print student report");
        System.out.println("(5) Exit Application");
        
        System.out.print("\nEnter your choice (1-5): ");
        String showtime = scanner.nextLine();
        
        switch (showtime) {
            case "1": saveStudent(); break;
            case "2": searchStudent(); break;
            case "3": deleteStudent(); break;
            case "4": studentReport(); break;
            case "5": exitApplication(); break;
            default: 
                
                if (!showtime.matches("[1-5]")) {
        System.out.println("Invalid choice! Enter 1-5.");
        return;
}
                showMenu();
        }
    }

    private void saveStudent() {
        System.out.println("\nCAPTURE A NEW STUDENT");
        System.out.println("********************");
        
        int id = getValidNumberInput("\nEnter the student id: ");
        scanner.nextLine(); //Consumes the newline of data and then   returns as a string
        
        System.out.print("\nEnter the student name: ");
        String name = scanner.nextLine();// Consumes the newline of data and then   returns as a string
        
        int age = 0;
        while (age< 16) {
            age = getValidNumberInput("\nEnter the student age : ");// if age  are between the required it will print
            if (age<=16) {
                System.out.println("\nYou have entered an incorrect student age!");
            }
        }
        scanner.nextLine(); // Consumes the newline 
        
        System.out.print("\nEnter the student email: ");
        String email = scanner.nextLine();
        
        System.out.print("\nEnter the student course: ");
        String course = scanner.nextLine();
        
        students.add(new Student(id, name, age, email, course));
        System.out.println("\nStudent details saved successfully!");
        
        returnToMainMenu();
    }

    private void searchStudent() {// Get student ID to search for
    System.out.println("\nSEARCH FOR A STUDENT");
    System.out.println("****************************************");
    int searchId = getValidNumberInput("Enter the student id to search: ");//calls a helper method getValidNumberInput
    boolean found = false;
    
    for (Student student : students) {// Loop through all students
        if (student.getId() == searchId) {  // Print the student details if found
          
            printStudentDetails(student);//method that display student information
            found = true;
            break;  // Exit since we found the student
        }
    }
    if (!found) {
        System.out.println("\nStudent with ID " + searchId + " was not found!");// If student wasn't found will print
    }
    returnToMainMenu();
}
private void deleteStudent() { // Get student ID to delete
    System.out.println("\nDELETE A STUDENT");
    System.out.println("****************");
      int deleteId = getValidNumberInput("Enter the student id to delete: ");//calls a helper method getValidNumberInput
      boolean found = false;
    
    for (Student student : students) {// Search for the student
        if (student.getId() == deleteId) {
            found = true;
            
            // Ask for confirmation
            System.out.print("\nAre you sure you want to delete student " + deleteId + "? (y/n): ");
            String confirmation = scanner.nextLine();
            
            if (confirmation.equalsIgnoreCase("y")) {
                students.remove(student);
                System.out.println("Student with ID " + deleteId + " was deleted!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            break; //  since we found the student
        }
    }
    if (!found) {
        System.out.println("\nStudent with ID " + deleteId + " was not found!");// If student wasn't found will print 
    }
    returnToMainMenu();
}

    private void studentReport() {
        System.out.println("\nSTUDENT REPORT");
        System.out.println("*************************");
        
        if (students.isEmpty()) {
            System.out.println("No students in the system!");
        } else {
            for (int i = 0; i < students.size(); i++) {
                System.out.println("\nSTUDENT " + (i + 1));
                printStudentDetails(students.get(i));
            }
        }
        
        returnToMainMenu();
    }

    private void exitApplication() {
        System.out.print("\nAre you sure you want to exit? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.println("Exiting application...");
            scanner.close();
            System.exit(0);
        } else {
            showMainMenu();// this will return you to the main menu
        }
    }

    private void printStudentDetails(Student student) {
        System.out.println("---");
        System.out.println("STUDENT ID: " + student.getId());
        System.out.println("STUDENT NAME: " + student.getName());
        System.out.println("STUDENT AGE: " + student.getAge());
        System.out.println("STUDENT EMAIL: " + student.getEmail());
        System.out.println("STUDENT COURSE: " + student.getCourse());
        returnToMainMenu();
    }

    private int getValidNumberInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());// tries to convert the String into an int                

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private void returnToMainMenu() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();// Consumes the newline
        showMainMenu(); // show the menu
    }
}

  
    
