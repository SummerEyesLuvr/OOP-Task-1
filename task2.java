import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius of the ball: ");
        double r = scanner.nextDouble();
        if (r <= 0) {
            System.out.println("Error: radius must be greater than 0.");
        }
        else {
            double pi = 3.1416;
            double volume = 4.0 / 3 * pi * r * r * r;
            System.out.println("The volume of the ball is: "+ volume);
        }
        scanner.close();
    }
}
