// Program to convert kilometers into miles using user input

import java.util.Scanner;

class KilometerInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double conversionFactor = 1.6;

        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        double miles = km / conversionFactor;

        System.out.println("The total miles is " + miles +
                " mile for the given " + km + " km");

        input.close();
    }
}