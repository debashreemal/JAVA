
public class LibraryManagement {
    public static void main(String[] args) {
        Book b = new Book(101, "Debss world", "Debashree");
        b.display();
        b.returnBook();
        b.display();
    }
}

class Book{
    int id;
    String title;
    String author;
    Boolean available = true;

    Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void issueBook(){
        if (available){
            available = false;   //gave the book 
            System.out.println("Book Issued");
        }
        else{                  
            System.out.println("Already Issued");
        }
    }

    void returnBook(){
        if(!available){
            available = true;   //there is no book 
            System.out.println("Book Returned");
        }
        else{
            System.out.println("Not Issued");
        }
    }

    void display(){
        System.out.println("Book Id: " + id);
        System.out.println("Book Title: " + title);
        System.out.println("Book Author: " + author);
        System.out.println("Book Available: " + available);
    }

}