class REstaurant{
    protected String name;
    protected double price;

    REstaurant(String name, double price){
        this.name = name;
        this.price = price;
    }

    int estimateDeliveryTime(){
        return 40;
    }

    double calculateTotalBill(){
        return price*1.1;
    }
}

class fastFoodRestaurant extends REstaurant{
    fastFoodRestaurant(String name, double price){
        super(name, price);
    }
    @Override
    int estimateDeliveryTime(){
        return 20;
    }

    @Override
    double calculateTotalBill() {
        return price*1.15;
    }
}

class fineDiningRestaurant extends REstaurant{
    fineDiningRestaurant(String name, double price){
        super(name, price);
    }
    @Override
    int estimateDeliveryTime(){
        return 20;
    }
}



public class restaurant_35 {
    static void main(String[] args) {
        fastFoodRestaurant ff = new fastFoodRestaurant("SUST FF", 120);
        fineDiningRestaurant fine = new fineDiningRestaurant("Le meridien", 120);
        REstaurant r1 = new REstaurant("Abc", 34);
        System.out.println(ff.calculateTotalBill());
        System.out.println(fine.calculateTotalBill());
        System.out.println(r1.calculateTotalBill());



    }
}
