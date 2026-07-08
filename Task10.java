import java.util.Scanner;

public class Task10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter integer a: ");
        int a = sc.nextInt();
        System.out.print("enter integer b: ");
        int b = sc.nextInt();
        System.out.print("enter any of  the following symbols for calculation(+,-,*,/): ");
        char op = sc.next().charAt(0);

        if (op != '+' && op != '-' && op != '*' && op != '/') {
            System.out.print("Error: Invalid operator");
        }

        if(op == '+'){
            long ans = a + b;
            System.out.print(ans);
        }
        else if(op == '-'){
            long ans = a - b;
            System.out.print(ans);
        }
        else if(op == '*'){
            long ans = a * b;
            System.out.print(ans);
        }
        else{
            double ans = (double)a/b;
            System.out.print(ans);
        }


    }
}
