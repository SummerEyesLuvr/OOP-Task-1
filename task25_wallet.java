public class task25_wallet {
    static double deposit(double balance, double amount){
        return balance+amount;
    }
    static double withdraw(double balance, double amount){
        if(balance < amount){
            System.out.println("There is not enough balance in your bank account");
            return balance;
        }
        return balance - amount;
    }

    public static void main(String[] args) {
        double balance_1 = 10000;
        double balance_2=30000;
        balance_1 = deposit(balance_1, 1000);
        balance_2 = withdraw(balance_2, 100000);
        balance_2 = withdraw(balance_2, 100.56);

        System.out.println(balance_1);
        System.out.println(balance_2);

    }

}
