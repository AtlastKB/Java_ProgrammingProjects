//Batul Keneth D. ITE102

import MyPackage.MyClass;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean run = true; //To make while loop

        while (run) { //To make the entire program loop again
            System.out.println("-----------------------------");
            System.out.println("         MENU OPTIONS");
            System.out.println("-----------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.println();

            try { //Will test the code for errors
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) { //Using the choice to get to a specific option of the menu
                    case 1: { //All cases from 0-5 are called/invoke in the main method under the switch statement cases
                        System.out.print("Enter celcius: ");
                        double c = sc.nextDouble();
                        MyClass.celsiusToFahrenheit(c);
                        break;
                    }
                    case 2: { 
                        System.out.print("Enter a number: ");
                        int num = sc.nextInt();
                        MyClass.isEven(num);
                        break;
                    }
                    case 3: {
                        System.out.print("Enter inches: ");
                        double inch = sc.nextDouble();
                        MyClass.InchesToCmConverter(inch);
                        break;
                    }
                    case 4: {
                        System.out.print("Enter length: ");
                        int length = sc.nextInt();
                        System.out.print("Enter width: ");
                        int width = sc.nextInt();
                        MyClass.rectangleConverter(length, width);
                        break;
                    }
                    case 5: {
                        System.out.print("Enter starting number: ");
                        int start = sc.nextInt();
                        System.out.print("Enter ending number: ");
                        int end = sc.nextInt();
                        int sum = MyClass.addRangeOfNumbers(start, end);
                        System.out.println("The sum of the number between " + start + " and " + end + " is: " + sum);
                        break;
                    }
                    case 0: { //if user enters 0 it will make boolean false ending while loop.
                        System.out.println("Exiting... Goodbye!");
                        run = false;
                        break;
                    }
                    default: { 
                        System.out.println("Invalid Input, please try again.");
                        break;
                    }
                }
         //The exceptions below tells what the error might be, it could be a input mismatch from the user or something else. it will restart program if there is an error.
            } catch (InputMismatchException e) { 
                System.out.println("Invalid Input, please try again.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Something Went Wrong");
            }
        }
        sc.close();
    }
}
