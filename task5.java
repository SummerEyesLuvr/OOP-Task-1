import java.util.Scanner;

public class task5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the arm of the equilateral triangle: ");
        double arm = scanner.nextDouble();
        if(arm <= 0){
        System.out.println("Error: the length of the arm should be greater than 0.");
        }
        else{
            double area = (Math.sqrt(3)/4) * arm * arm;
            System.out.println("The area of the equilateral triangle is: "+  area);
        }
        scanner.close();
    }
}
