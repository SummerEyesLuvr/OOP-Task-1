class store{
//    String category;
//    double minPrice, maxPrice;
//    String brand;
//    boolean isBrand;
//
//    store(String category, double minPrice, double maxPrice, String brand){
//        this.category = category;
//        this.minPrice = minPrice;
//        this.maxPrice = maxPrice;
//        this.brand = brand;
//        this.isBrand = true;
//    }
//    store(){
//        this(null, 0, 0, null);
//    }

    public static void filter(String category){
        System.out.println("Filtering products based on category: " + category);
    }
    public static void filter(double minPrice, double maxPrice){
        System.out.println("Filtering products from $" + minPrice+ " to $"+ maxPrice);
    }
    public static void filter(String brand, boolean isBrand){
        if(isBrand) {
            System.out.println("Filtering products based on products from brand: " + brand);
        }
    }
    public static void filter(String category, double minPrice, double maxPrice){
        filter(category);
        filter(minPrice, maxPrice);
    }
    public static void filter(String category, double minPrice, double maxPrice, String brand){
        filter(category, minPrice, maxPrice);
        if(brand != null) {
            filter(brand, true);
        }
    }

}

public class task24 {
    public static void main(String[] args) {
       store.filter("Dress");
       store.filter(50,1000);
       store.filter("Lacemade", true);
        System.out.println();
    }
}
