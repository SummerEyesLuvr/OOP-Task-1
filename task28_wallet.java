class wallet_1 {
    private double balance;
    static int counter = 0;
    int id;
    String mode = "None";

    wallet_1(double balance){
        this.balance = balance;
        id = ++counter;
    }
    wallet_1(){
        this(0);
    }

    void deposit(double amount){
        balance+=amount;
    }
    void withdraw(double amount) {
        if (balance < amount) {
            System.out.println("There is not enough balance in your bank account, id no:"+ this.id);
            return;
        }
        mode = "Normal";
        balance-=amount;
    }
    void withdraw(double amount, String mode) {
        if (balance < amount) {
            System.out.println("There is not enough balance in your bank account, id no:"+ this.id);
            return;
        }
        this.mode = mode;
        balance-=amount;
    }


    double getBalance(){
        return this.balance;
    }

    void printInfo(){
        System.out.println("The id is: "+ id);
        System.out.println("The balance is: "+ balance);
        System.out.println("Last withdraw method: "+ mode);
    }
}

public class task28_wallet {
    static void addBonus(wallet_1 w, double amount){
        System.out.println("You get a bonus of "+ amount + " on your account id:" + w.id);
        w.deposit(amount);
    }

    static void swap(wallet_1 w1, wallet_1 w2){
        wallet_1 temp = w1;
        w1 = w2;
        w2 = temp;
    }
    static void main(String[] args) {
        wallet_1 w1 = new wallet_1(20000);
        wallet_1 w2 = new wallet_1();
        wallet_1 w3 = new wallet_1(100000);
        w1.deposit(1000);
        w2.deposit(1000);
        w1.withdraw(100, "ATM");
        w2.withdraw(10000);
        w3.withdraw(10000, "ATM");
        w3.withdraw(1000, "Online");
        addBonus(w1, 100);
        w1.printInfo();
        w2.printInfo();
        w3.printInfo();
        swap(w1, w2);
        w1.printInfo();
        w2.printInfo();
    }
}
