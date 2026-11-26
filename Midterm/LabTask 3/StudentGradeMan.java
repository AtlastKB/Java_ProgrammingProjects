//Keneth D. Batul ITE102

import java.util.Scanner;

//Declares Class with a Value returning method with parameter method to get average.
public class StudentGradeMan {
    public static float getAverage(float a, float b, float c) {
        float average = (a + b + c) / 3f; 
        return average;
    }
    
    //Value returning method with parameter to get if student passed or failed using if else.
    public static String getRemark(float average) {
        String remarks;

        if (average >= 60) { 
            remarks = "Passed"; 
        } else {
            remarks = "Failed";
        }
        return remarks; 
    }

    // void method with parameter to get student information using String parameters.
    public static void studInfo(String stuNum, String stuName, String course, String year) {
        System.out.println("Student Details: " + stuNum + " " + course + " " + year);
        System.out.println("Full Name: " + stuName);
    }

    //Value returning method with parameter that has options whether grade is letter or numerical using switch.
    public static String getEquiv(float average, char choice) {

        String result = "";

        switch (choice) {
            case 'L': case 'l': {
                if (average >= 90 && average <= 100) {
                    result = "A";
                } else if (average >= 83 && average < 90) {
                    result = "B";
                } else if (average >= 75 && average < 83) {
                    result = "C";
                } else if (average >= 60 && average < 75) {
                    result = "D";
                } else if (average < 60) {
                    result = "F";
                } else {
                    result = "Error Invalid Grade";
                }
                break;
            }

            case 'N': case 'n': {
                if (average >= 96 && average <= 100) {
                    result = "4.00";
                } else if (average >= 90 && average < 96) {
                    result = "3.50";    
                } else if (average >= 84 && average < 90) {
                    result = "3.00";
                } else if (average >= 77 && average < 84) {
                    result = "2.50";
                } else if (average >= 70 && average < 77) { 
                    result = "2.00";
                } else if (average < 70) {
                    result = "1.00";
                } else {
                    result = "Error Invalid Grade";
                } 
                break;
            }
            default: 
                result = "Invalid Choice";
        }
        return result;
    }

    //Void method with parameters to display the results of average, grade, and remark of student.
    public static void displayResult(float average, String remarks, char choice) {
        System.out.printf("Average: %.2f%n", average);
        if (choice == 'L' || choice == 'l') {
            System.out.println("Letter Grade is: " + getEquiv(average, choice));
        } else {
            System.out.printf("Numerical Grade is: %s%n", getEquiv(average, choice));
        }
        System.out.println("Remark: " + remarks); 
    }
 
    //The main method to display/invoke everything, and uses scanner to get user inputs. 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  

        System.out.println("----------------------------------");
        System.out.println("Sample Output");
        System.out.println("----------------------------------");

        System.out.print("Student Number: ");
        String stuNum = sc.nextLine();
        System.out.print("Student Name: ");
        String stuName = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Year Level: ");
        String year = sc.nextLine();

        System.out.println("----------------------------------");

        System.out.println("Enter Grades"); 
        System.out.print("Grade 1: "); 
        float a = sc.nextFloat(); 
 
        System.out.print("Grade 2: "); 
        float b = sc.nextFloat(); 
 
        System.out.print("Grade 3: ");
        float c = sc.nextFloat(); 

        System.out.println("----------------------------------");
        float average = getAverage(a, b, c);
        String remarks = getRemark(average);

        System.out.print("Display Letter Grade or Numerical Grade[L|N]? ");
        char choice = sc.next().charAt(0);
        System.out.println();
        System.out.println("----------------------------------");
        studInfo(stuNum, stuName, course, year);
        System.out.println("----------------------------------");
        displayResult(average, remarks, choice);

        sc.close();
    }
}
    