import java.util.Scanner;

public class Distance {
    //import java.util.Scanner;


        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // Input
            System.out.print("Enter distance in feet: ");
            double distanceInFeet = scanner.nextDouble();

            // Convert to yards
            double yards = distanceInFeet / 3;

            // Convert to miles
            double miles = yards / 1760;

            // Output
            System.out.println("The distance in yards is " + yards
                    + " while the distance in miles is " + miles);

            scanner.close();
        }
    }

