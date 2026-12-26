// Program to calculate maximum number of handshakes

import java.util.Scanner;

class Handshakes {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("Maximum number of handshakes is " + handshakes);

        input.close();
    }
}