// Program to convert centimeters into feet and inches

import java.util.Scanner;

class HeightConversion {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in centimeters: ");
        double height = input.nextDouble();

        double totalInches = height / 2.54;
        double feet = totalInches / 12;
        double remainingInches = totalInches % 12;

        System.out.println("Your Height in cm is " + height +
                " while in feet is " + feet +
                " and remaining inches is " + remainingInches);

        input.close();
    }
}