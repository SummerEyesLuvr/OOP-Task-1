import java.util.Scanner;

public class task4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the temperature in Celsius: ");
        double c = scanner.nextDouble();
        double f = 9.0 * c / 5 + 32.0;
        System.out.println("The temperature in Fahrenheit is: " + f);

    }
}
