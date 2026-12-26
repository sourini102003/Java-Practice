// Program to convert pounds into kilograms

import java.util.Scanner;

class PoundsToKilograms {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        double conversionFactor = 2.2;
        double weightInKg = weight / conversionFactor;

        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + weightInKg);

        input.close();
    }
}