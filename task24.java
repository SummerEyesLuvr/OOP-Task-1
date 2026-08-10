class store{
    String category;
    double minPrice, maxPrice;
    String brand;
    boolean isBrand;

    store(String category, double minPrice, double maxPrice, String brand){
        this.category = category;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.brand = brand;
        this.isBrand = true;
    }
    store(){
        this(null, 0, 0, null);
    }

    public void filter(String category){
        System.out.println("Filtering products based on category: " + category);
    }
    public void filter(double minPrice, double maxPrice){
        System.out.println("Filtering products from $" + minPrice+ " to $"+ maxPrice);
    }
    public void filter(String brand, boolean isBrand){
        if(isBrand) {
            System.out.println("Filtering products based on products from brand: " + brand);
        }
    }
    public void filter(String category, double minPrice, double maxPrice){
        filter(category);
        filter(minPrice, maxPrice);
    }
    public void filter(String category, double minPrice, double maxPrice, String brand){
        filter(category, minPrice, maxPrice);
        if(brand != null) {
            filter(brand, true);
        }
    }

}

public class task24 {
    public static void main(String[] args) {
        store s1 = new store("Dress", 50, 1000, "Lacemade");
        s1.filter(s1.category);
        System.out.println();
        s1.filter(s1.minPrice, s1.maxPrice);
        System.out.println();
        s1.filter(s1.brand, true);
        System.out.println();
        s1.filter(s1.category, s1.minPrice, s1.maxPrice);
        System.out.println();
        s1.filter(s1.category, s1.minPrice, s1.maxPrice, s1.brand);
        System.out.println();
    }
}
