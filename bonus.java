import java.util.Scanner;

public class bonus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Salary: ");
        int salary = sc.nextInt();
        System.out.print("Target sales percentage: ");
        int targetSales = sc.nextInt();
        System.out.print("Attendance percentage: ");
        int attendance = sc.nextInt();

        double bonus = 0.0;
        if(targetSales >= 95 && attendance == 100) bonus = salary * 0.6;
        else if(targetSales >= 95 && attendance >= 90) bonus = salary * 0.4;
        else if(targetSales >= 80 && attendance == 100) bonus = salary * 0.4;
        else if(targetSales >= 80 && attendance >= 90) bonus = salary * 0.2;
        else bonus = salary * 0.05;

        int total = salary + (int)Math.floor(bonus);
        System.out.println("Your total salary is: " + total);
    }
}
