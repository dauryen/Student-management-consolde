
package org.example;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentDAO std = new StudentDAO();

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1: {
                    System.out.println("Add Student");

                    System.out.print("Student name: ");
                    String name = scanner.nextLine();

                    if (NameValidator.isValidPersonName(name)) {
                        System.out.println("Invalid name! Please enter a valid name.");
                        break;
                    }

                    System.out.print("Student age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    if (age <= 0) {
                        System.out.println("Invalid age! Age must be greater than 0.");
                        break;
                    }

                    System.out.print("Student email: ");
                    String email = scanner.nextLine();

                    if (EmailValidator.isValid(email)) {
                        System.out.println("Valid email");
                       boolean result = std.addStudent(name, age, email);
                       if (result){

                       }
                       else{
                           System.out.print("Update failed!");
                       }
                    } else {
                        System.out.println("Invalid email!");
                    }

                    break;
                }

                case 2: {
                    System.out.println("All Students");

                    ArrayList<Student> students = std.getAllStudents();

                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(
                                            s.getId() + " | " +
                                            s.getName() + " | " +
                                            s.getAge() + " | " +
                                            s.getEmail()
                            );
                        }
                    }

                    break;
                }

                case 3: {
                    System.out.println("Update Student");

                    System.out.print("Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("New name: ");
                    String name = scanner.nextLine();

                    if (!NameValidator.isValidPersonName(name)) {
                        System.out.println("Invalid name! Please enter a valid name.");
                        break;
                    }

                    System.out.print("New age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    if (age <= 0) {
                        System.out.println("Invalid age! Age must be greater than 0.");
                        break;
                    }

                    System.out.print("New email: ");
                    String email = scanner.nextLine();

                    if (EmailValidator.isValid(email)) {
                        System.out.println("Valid email");
                        boolean result  = std.updateStudent(id, name, age, email);
                        if(result){
                        }
                        else{
                            System.out.print("Update failed!");
                        }
                    } else {
                        System.out.println("Invalid email!");
                    }

                    break;
                }

                case 4: {
                    System.out.println("Delete Student");

                    System.out.print("Enter student ID: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    boolean result = std.deleteStudent(deleteId);
                    if(result){

                    }
                    else{
                        System.out.println("Delete failed1");
                    }


                    break;
                }

                case 5: {
                    System.out.println("Goodbye!");
                    break;
                }

                default: {
                    System.out.println("Invalid option! Try again.");
                }
            }
        }

        scanner.close();
    }
}
