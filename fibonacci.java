public class fibonacci {
    static void main(String[] args){
        int first = 0;
        int second = 1;
        int n = 12;
        for(int i = 0;i < n; i++){
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
