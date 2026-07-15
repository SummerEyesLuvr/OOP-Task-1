public class medal {
    public static void main(String[] args){
        boolean isStudent = true;
        double gpa = 3.56;
        if(isStudent){
            if(gpa >= 3.5){
                System.out.println("You are awarded with a medal for your letter grade");
            }
        }
        else{
            System.out.println("You will not be awarded with a medal");
        }

    }
}
