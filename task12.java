public class task12 {

    public static void forLoop(int n){
        System.out.println("Using for loop: ");
        for(int i = n ; i <= 20; i+=2){
            System.out.print(i + " ");
        }
        System.out.print("\n");
    }
    public static void whileLoop(int i){
        System.out.println("using while loop:");
        while(i <= 20){
            System.out.print(i + " ");
            i+=2;
        }
        System.out.print("\n");
    }
    public static void doWhileLoop(int i){
        System.out.println("Using do while loop: ");
        do{
            System.out.print(i + " ");
            i+=2;
        }while(i <= 20);
        System.out.print("\n");
    }
    public static void main(String[] args){
    task12.forLoop(2);
    task12.whileLoop(2);
    task12.doWhileLoop(2);
    task12.forLoop(1);
    task12.whileLoop(1);
    task12.doWhileLoop(1);


    }

}



