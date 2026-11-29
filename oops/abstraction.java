import java.util.ArrayList; 


class Main{
   
    public static void main(String args[]){
       Library library = new Library("City Library", "123 road", "John Doe");
       Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "Scribner");
       Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "J.B. Lippincott & Co.");
       library.addBook(book1);
       library.addBook(book2);
        System.out.println("Book in library" + library.books());
       Member student = new Student("Alice");
       Member premiumMember = new PremiumMember("Bob");
       library.addMember(student);
       library.addMember(premiumMember);
               System.out.println("Members in library"+library.members());
       student.borrowBook(book1);
       premiumMember.borrowBook(book1);
    }
}


class Library{
    private String name;
    private String address;
    private String owner;
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    Library(String name, String address, String owner){
        this.name = name;
        this.address = address;
        this.owner = owner;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }
    public String name(){
        return this.name;
    }
    public String address(){
        return this.address;
    }
    public String owner(){
        return this.owner;
    }
    public ArrayList<Book> books(){
        return this.books;
    }
    public ArrayList<Member> members(){
        return this.members;
    }
    public void addBook(Book book){
        this.books.add(book);
    }
    public void addMember(Member member){
        this.members.add(member);
    }
}

class Book{
    private String title;
    private String author;
    private String publisher;
    private String bookNo;
    private boolean isAvailable;
    Book(String title, String author, String publisher){
        this.title= title;
        this.author = author;
        this.publisher = publisher;
        this.bookNo = "BOOK-" + System.currentTimeMillis(); // Simple book number generation
        this.isAvailable = true;
    }
    public boolean ifAvailable(){
        if(this.isAvailable){
            return true;
        }
        return false;
    }
    
    public void borrow(){
        if(this.isAvailable){
            this.isAvailable = false;
        }else{
            System.out.println("Book is not available for borrow");
        }
    }
    public void returnBook(){
        if(!this.isAvailable){
            this.isAvailable = true;
        }else{
            System.out.println("Book is not available for returb");
        }
    }
    
    public String title(){
        return this.title;
    }
    // ... so on details

}

/// Abstraction example
abstract class Member{
    private String name;
    private String memberId;
    private int borrowLimit;
    private ArrayList<Book> borrowedBooks;

    Member(String name, int borrowLimit){
        this.name= name;
        this.memberId = "MEM-" + System.currentTimeMillis(); // Simple member ID generation
        this.borrowLimit = borrowLimit;
        this.borrowedBooks = new ArrayList<>();
    }
    public int borrowLimit(){
        return this.borrowLimit;
    }
    public void borrowBook(Book book){
        if(this.borrowedBooks.size() < this.borrowLimit && book.ifAvailable()){
            this.borrowedBooks.add(book);
            // Mark the book as borrowed
            book.borrow();
            
        }else{
            System.out.println("Cannot borrow the book. Either limit reached or book not available.");
        }
    }
}

class Student extends Member{
    Student(String name){
        super(name, 5);
    }

}
class PremiumMember extends Member{
    PremiumMember(String name){
        super(name, 10);
    }
}