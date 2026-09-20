import java.util.Scanner;

public class countOccuranxe_31 {

    static int countOccuranceof(String str, char c)
    {
        c = Character.toLowerCase(c);
        int count = 0;
        for(int i = 0; i < str.length();i++){

            if(Character.toLowerCase(str.charAt(i)) == c){
                count++;
            }
        }
        return count;
    }

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char aa = sc.next().charAt(0);
        System.out.println(countOccuranceof(str, aa));
    }
}
