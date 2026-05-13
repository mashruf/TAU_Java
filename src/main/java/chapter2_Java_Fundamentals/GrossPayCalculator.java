// First we have created a new java project
// Then src-->main-->java, we have created a package
// The package contains all the source code
// The name of the package should start with lowercase letter
// Inside the package, we will create a class
// The name of the class should start with an uppercase letter



// our project has a package so the package is imported
package chapter2_Java_Fundamentals;

import java.util.Scanner;

public class GrossPayCalculator {

    // when we will want to execute a class, first it will look for the main method
    public static void main(String[] args) {

        System.out.println("Enter the number of hours the employee worked");

        Scanner input = new Scanner(System.in); // to take input from user
        int hours = input.nextInt();

        System.out.println("Enter the employee's pay rate");
        double payRate = input.nextDouble();


        input.close(); // closing scanner after taking all the user input

        // grossPay is double
        // because we will multiply an int with a double variable
        // which will return a double value
        double grossPay = hours * payRate;


        System.out.println("The employee's gross pay is: "+ grossPay);



    }
}


// we can declare a variable like following:
// variableName
// variable$
// variable_
// variable_name
// variable1

