import java.util.Scanner;

public class reverse_29 {
   public static void main(String[] args) {
        String str;
        Scanner sc = new Scanner(System.in);

        str = sc.nextLine();
       String strreversed = new StringBuilder(str).reverse().toString();

       System.out.println(strreversed);
    }
}
