import student.Student;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static Student findById(Student[] students, int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public static boolean checkIDIsExist(int id, Student[] students) {
        boolean flag = false;

        for (Student student : students) {
            if (student != null) {
                if (student.getId() == id) {
                    flag = true;
                    break;
                }
            }
        }
        return flag;
    }

    public static double generateAndCheckGrade() {
        double grade = 0;
        boolean state = true;
        while (state) {
            grade = sc.nextDouble();
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid Input Try Again...");
            } else {
                state = false;
            }

        }
        return grade;
    }

    //---------------menu methods------------------
    public static void displayAll(Student[] students) {
        System.out.println("We have " + Student.getStudentCount() + " Students");
        for (Student student : students) {
            student.displayInfo();
        }
    }

    public static void searchByID(Student[] students, int id) {
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student Not Found");

        } else {
            s.displayInfo();

        }


    }

    public static void updatesGrade(Student[] students) {
        System.out.println("Enter The ID");
        int updatesGradeID = sc.nextInt();
        Student s = findById(students, updatesGradeID);
        if (s == null) {
            System.out.println("student not found");
            return;
        } else {
            System.out.println("Enter The Grade In Math");
            double updateMathGrade = generateAndCheckGrade();
            s.setMathGrade(updateMathGrade);
            System.out.println("Enter The Grade In Science");
            double updateScienceGrade = generateAndCheckGrade();
            s.setScienceGrade(updateScienceGrade);
            System.out.println("Grades Updated Successfully");

        }
    }

    public static void highestAverage(Student[] students) {
        double maxAverage = students[0].getAverage();
        int index = 0;
        for (int i = 1; i < students.length; i++) {
            if (maxAverage < students[i].getAverage()) {
                maxAverage = students[i].getAverage();
                index = i;
            }
        }
        students[index].displayInfo();
    }

    public static void displayPassed(Student[] students) {
        int countFailed = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equalsIgnoreCase("Pass")) {
                students[i].displayInfo();
            } else countFailed++;

        }
        if (countFailed == students.length) {
            System.out.println("No one Pass");
        }

    }

    public static void passAndFailTotals(Student[] students) {
        int totalStudents = Student.getStudentCount();
        int passedCounter = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {

                passedCounter++;
            }

        }
        System.out.println("The Number Of Pass Students is : " + passedCounter);
        System.out.println("The Number Of Failed Students is : " + (totalStudents - passedCounter));
    }

    public static void displaySortedByAverage(Student[] students) {
        Student[] sorted = new Student[students.length];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = students[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getAverage() < sorted[j + 1].getAverage()) {
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < sorted.length; i++) {
            sorted[i].displayInfo();
        }
    }
    // ---------menu setup---------

    public static void menu(Student[] students) {

        int input;
        do {
            System.out.println("============================");
            System.out.println("1.Display All.\n2.Search by ID.\n3.Update Grades.\n4.Highest average.\n5.Display Passed Students\n6.Pass/fail totals\n7.Display Sorted By Average\n0.Exit");
            System.out.println("============================");
            input = sc.nextInt();

            switch (input) {
                case 0:
                    System.out.println("Goodbye");
                    break;
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    System.out.println("Enter The ID of Student Who You are Want to Search");
                    int searchID = sc.nextInt();
                    searchByID(students, searchID);
                    break;
                case 3:
                    updatesGrade(students);
                    break;
                case 4:
                    highestAverage(students);
                    break;
                case 5:
                    displayPassed(students);
                    break;
                case 6:
                    passAndFailTotals(students);
                    break;
                case 7:
                    displaySortedByAverage(students);
                    break;
                default:
                    System.out.println("Enter valid Input...");
            }

        } while (input != 0);
    }

    public static void main(String[] args) {
        int studentNum;
        int studentID;
        String studentName;
        double scienceGrade;
        double mathGrade;
// this (do while) for take valid number of students for
        do {
            System.out.println("Enter Number of Student");
            studentNum = sc.nextInt();
            if (studentNum <= 0) {
                System.out.println("Please Enter Positive Number");
            }
        } while (studentNum <= 0);

        Student[] students = new Student[studentNum];
// this loop for generate data into an array of object for each student
        boolean flag;
        for (int i = 0; i < students.length; i++) {
flag=true;
            do {
                System.out.println("Enter Student ID");
                studentID = sc.nextInt();
                if (!checkIDIsExist(studentID, students)) {
                    System.out.println("Enter Student Name");
                    studentName = sc.next();
                    System.out.println("Enter The Grade For " + studentName + "'s Student In Math");
                    mathGrade = generateAndCheckGrade();
                    System.out.println("Enter The Grade For " + studentName + "'s Student In Science");
                    scienceGrade = generateAndCheckGrade();
                    students[i] = new Student(studentID, studentName, mathGrade, scienceGrade);
                    System.out.println("added ");
                    flag=false;

                }
                else {
                    System.out.println("The ID Is Already Exist Try Again");
                }


            } while (flag);

        }



        menu(students);


    }


}
