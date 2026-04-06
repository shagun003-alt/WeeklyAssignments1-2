import java.util.Scanner;

public class Temperature {
    //import java.util.Scanner;


        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // Input
            System.out.print("Enter temperature in Celsius: ");
            double celsius = scanner.nextDouble();

            // Conversion
            double fahrenheitResult = (celsius * 9 / 5) + 32;

            // Output
            System.out.println("The " + celsius + " celsius is "
                    + fahrenheitResult + " fahrenheit");

            scanner.close();
        }

}
