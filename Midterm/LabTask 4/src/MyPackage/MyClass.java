//Batul Keneth D. ITE102

package MyPackage;

public class MyClass {
     public static double celsiusToFahrenheit(double c) //Uses Value returning method with parameter to convert celsius to fahrenheit
    {
        double Fahrenheit = (c * 1.8) + 32;
        System.out.printf("Fahrenheit of %sC is: %.2f%n", c, Fahrenheit);
        return Fahrenheit;
    }

    public static String isEven(int num) { //Value returning method with parameter with if else statement to determine if a number is even or odd using modulus
        String result;
        if (num % 2 == 0) {
            result = "Even Number";
        } else {
            result = "Odd Number";
        }
        System.out.println("The number is: " + result);
        return result;
    }

    public static void InchesToCmConverter(double i) { //Void method with parameter which uses multiplication to convert inches to cm
        double cm = i * 2.4;
        System.out.printf("In centimeters: %.2f", cm);
        System.out.println();
    }

    public static int rectangleConverter(int l, int w) { //Value returning method with parameter which uses multiplication to get area of rectangle
        int rectangle = l * w;
        System.out.println("The area of the rectangle is: " + rectangle);
        return rectangle;
    }

    public static int addRangeOfNumbers(int s, int e) { //Value returning with parameter, and recursion method to get the sum of the range between 2 numbers.
        if (s > e) {
            return 0;
        } else {
            return s + addRangeOfNumbers(s + 1, e);
        }
    }
}
