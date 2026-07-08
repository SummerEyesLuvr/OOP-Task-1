import java.util.Scanner;

public class task8 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int a = scanner.nextInt();
        if(a % 2 == 0){
            System.out.print("The number is even");
        }
        else{
            System.out.print("The number is odd");
        }
    }
}
