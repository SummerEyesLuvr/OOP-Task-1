public class library {
    String name;
    String borrowerName;
    static int booksIssued = 0;
    library(String name, String borrowerName){
        this.name = name;
        this.borrowerName = borrowerName;
        library.booksIssued++;
    }

}

public void main(String[] args) {
    library u1 = new library("Aparichita","Bella");
    library u2 = new library("Animal farm", "Henry");
    library u3 = new library("White nights", "Barry");
    System.out.println("The total number of books issued from the library are: "+ library.booksIssued);

}
