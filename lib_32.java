import java.util.Date;

class Books{
    public int bookId;
    public String bookName;
    public String bookAuthor;
    public String yearOfPub;
    public float price;
    public String status;

    Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price){
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    public void addNewBooks(){
        System.out.println("Adding new books");
    }
    public void deleteBooks(){
        System.out.println("Deleting books");
    }

    public void displayBookDetails(){
        System.out.println("ID: "+bookId);
        System.out.println("Book name: " + bookName);
        System.out.println("Author: "+bookAuthor);
        System.out.println("Years of publication: " + yearOfPub);
        System.out.println("Price: " + price);
        System.out.println("Status: "+ status);
    }

    public void inquiryBook(){
        System.out.println("Inquiring about book");
    }
}

class Librarian{
    public int id;
    public String name;

    Librarian(int id, String name){
        this.id = id;
        this.name = name;
    }

    public void searchBook(String name){
        System.out.println("Searching for book " + name);
    }

    public boolean verifyMember(String name){
        boolean c = false;
        if(name.equals(this.name)) {
            c = true;
        }
    return c;
    }

    public void orderBooks(){
        System.out.println("Ordering books");
    }

    public void sellBooks(){
        System.out.println("selling books");
    }
}

class Publisher{
    public int id;
    public String name;
    public String address;
    public int phoneNo;

    public void addPub(){
        System.out.println("Adding publisher");
    }

    public void modifyPub(){
        System.out.println("Modifying publisher");
    }

    public void deletePub(){
        System.out.println("Deleting publisher");
    }

    public void orderStatus(){
        System.out.println("Order status: pending");
    }
}

class user{
    public int userId;
    public String userName;
    public String userAddress;
    public int phoneNo;

    public void returnBooks(){
        System.out.println("Your book has been updated as returned");
    }

    public int payFine(Date dt){
        return 0;
    }

    public void addNewUser(){
        System.out.println("New member is being added");
    }
    public void deleteUser(){
        System.out.println("User is being deleted");
    }

    public void updateDetails(){
        System.out.println("Updating details...");
    }
    public void bookPurchase(){
        System.out.println("Purchasing books...");
    }

}


public class lib_32 {

}
