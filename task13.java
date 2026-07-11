public class task13 {
    public static int sum(int n){
        if(n <= 2) return n;
        return n + sum(n-2);
    }
    public static void main(String[] args){
        System.out.println("The sum of the first sequence is " + sum(20));
        System.out.print("The sum of the second sequence is " + sum(19));
    }
}
