import java.util.Scanner;

public class reverseArray {
    static void swap(int arr[], int i, int j){
        arr[i] = arr[i] ^ arr[j];
        arr[j] = arr[i] ^ arr[j];
        arr[i] = arr[i] ^ arr[j];
    }

   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter the number of integers in your array: ");
       int n = sc.nextInt();
       int arr[] = new int[n];
       for(int i = 0; i < n; i++){
           arr[i] = sc.nextInt();
       }
       for(int i = 0, j = n - 1; i < n/2 && j >= 0; i++, j--) {
           reverseArray.swap(arr, i, j);
       }
       for(int i = 0 ; i < n; i++){
           System.out.print(arr[i] + " ");
       }


   }

}
