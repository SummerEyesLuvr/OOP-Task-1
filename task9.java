import java.util.Scanner;

public class task9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int marks = scanner.nextInt();
        if(marks <= 100) {
            if (marks >= 80) {
                System.out.print("A+");
            } else if (marks >= 70) {
                System.out.print("A-");
            } else if (marks >= 60 && marks <= 69) {
                System.out.print("B");
            } else if (marks >= 40) {
                System.out.print("C+");
            } else if (marks >= 0) {
                System.out.print("F");
            }
        }
        else{
            System.out.print("Error: Invalid number ");
        }
    }
}
