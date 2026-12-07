public class dog {
    String name;
    int age;
    String breed;
    dog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void bark(){
        System.out.println("Woof!!");
    }

    void spin(){
        System.out.println(name + " is spinning");
    }

    void run(){
        System.out.println(name + " is running");
    }
}

class dog_demo{
    public static void main(String[] args) {
        dog d1 = new dog("Cammy", 6, "chinhuahua");

        d1.bark();
        d1.spin();
        d1.run();
    }
}
