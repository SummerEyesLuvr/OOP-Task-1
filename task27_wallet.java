class Wallet1 {
    private double balance;
    static int counter = 0;
    int id;

    Wallet1(double balance){
        this.balance = balance;
        id = ++counter;
    }
    Wallet1(){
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
        balance-=amount;
    }

    double getBalance(){
        return this.balance;
    }

    void printInfo(){
        System.out.println("The id is: "+ id);
        System.out.println("The balance is: "+ balance);
    }
}


public class task27_wallet {
    static void main(String[] args) {
        Wallet1 w1 = new Wallet1(20000);
        Wallet1 w2 = new Wallet1();
        w1.deposit(1000);
        w2.deposit(1000);
        w1.withdraw(100);
        w2.withdraw(10000);
        w1.printInfo();
        w2.printInfo();
    }
}
