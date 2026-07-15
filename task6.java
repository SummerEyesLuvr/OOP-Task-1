import java.util.Scanner;

public class task6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter side a = ");
        double a = scanner.nextDouble();
        System.out.print("Enter side b = ");
        double b = scanner.nextDouble();
        System.out.print("Enter side c = ");
        double c = scanner.nextDouble();

        if(a <= 0 || b <= 0 || c <= 0){
            System.out.println("Error: The values of a,b and c should be greater than 0.");
        }
        else if(a + b <= c || b+c <= a || c + a <= b){
            System.out.println("Error: The input values of a, b and c are not valid");
        }
        else{
            double s = (a + b + c) / 2;
            double area = s *(s-a)*(s-b)*(s-c);
            area = Math.sqrt(s);

            System.out.println("The area of the triangle is: "+ area);
        }

    }
}
