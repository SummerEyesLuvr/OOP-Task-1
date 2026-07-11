import java.util.Scanner;

public class Task10 {
    public static long add(int a, int b) {
        return (long) a + b;
    }

    public static long subtract(int a, int b) {
        return (long) a - b;
    }

    public static long multiply(int a, int b) {
        return (long) a * b;
    }

    public static double divide(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter integer a: ");
        int a = sc.nextInt();

        System.out.print("Enter integer b: ");
        int b = sc.nextInt();

        System.out.print("Enter one of the following symbols (+, -, *, /): ");
        char op = sc.next().charAt(0);

        if (op != '+' && op != '-' && op != '*' && op != '/') {
            System.out.println("Error: Invalid operator");
            return; // Stop the program
        }

        if(op ==  '+')
            System.out.println(add(a, b));

        else if(op == '-') {
            System.out.println(subtract(a, b));
        }

        else if(op == '*')
            System.out.println(multiply(a, b));


        else{
            if (b == 0) {
                System.out.println("Error: Division by zero");
            } else {
                System.out.println(divide(a, b));
            }

        }

        sc.close();
    }
}