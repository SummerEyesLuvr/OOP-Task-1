import java.util.Scanner;
import java.util.Arrays;

public class findMax {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of integers in your array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        int maxx = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            maxx= Math.max(maxx, arr[i]);
        }

        System.out.println("The greatest number in the array is: "+ maxx);
    }
}
