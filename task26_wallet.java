class wallet {
    private double balance;

    wallet(double balance){
        this.balance = balance;
    }
    wallet(){
        this(0);
    }

    void deposit(double amount){
        balance+=amount;
    }
    void withdraw(double amount) {
        if (balance < amount) {
            System.out.println("There is not enough balance in your bank account");
            return;
        }
        balance-=amount;
    }

    double getBalance(){
        return this.balance;
    }

}

public class task26_wallet {
    static void main(String[] args) {
        wallet w1 = new wallet(20000);
        wallet w2 = new wallet();
        w1.deposit(1000);
        w2.deposit(1000);
        w1.withdraw(100);
        w2.withdraw(10000);
        System.out.println("The balance of wallet 1 is: " + w1.getBalance());
        System.out.println("The balance of w2 is: "+w2.getBalance());
    }
}
