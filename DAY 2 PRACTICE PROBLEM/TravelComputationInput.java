// Program to calculate total travel distance and time

import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveller name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter first distance in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter second distance in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter first journey time in hours: ");
        int hours1 = input.nextInt();

        System.out.print("Enter first journey time in minutes: ");
        int minutes1 = input.nextInt();

        System.out.print("Enter second journey time in hours: ");
        int hours2 = input.nextInt();

        System.out.print("Enter second journey time in minutes: ");
        int minutes2 = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        int timeFromToVia = hours1 * 60 + minutes1;
        int timeViaToFinalCity = hours2 * 60 + minutes2;

        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The total distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and the total time taken is " +
                totalTime + " minutes");

        input.close();
    }
}