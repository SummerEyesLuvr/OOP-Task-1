import java.util.Scanner;

public class task7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");

        int num = scanner.nextInt();
        if(num > 0){
            System.out.print("The number is positive");
        }
        else if(num == 0){
            System.out.print("The number is zero");
        }
        else{
            System.out.print("The number is negative");
        }
    }
}
