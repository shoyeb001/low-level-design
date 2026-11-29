
class Main{
   
    public static void main(String args[]){
         Library library = new Library();
         library.createLibrary("City Library", "123 Main St", "John Doe");
    Book book = new Book();
        book.createBook("  The Great Gatsby", "F. Scott Fitzgerald", "Scribner", true);
        book.borrowBook();
        book.returnBook();
        library.getLibraryDetails();
        System.out.println("Is the book available? " + book.checkAvailability());
    }
}


class Library{
    private String name;
    private String address;
    private String owner;
    public void createLibrary(String name, String address, String owner){
        if(name!=null && !name.isEmpty() && address!=null && !address.isEmpty() && owner!=null && !owner.isEmpty()){
            this.name= name;
            this.address  = address;
            this.owner = owner;
        }else{
            System.out.println("Invalid library details provided.");
        }
    }
    public void changeOwner(String newOwner){
        if(newOwner!=null && !newOwner.isEmpty()){
            this.owner = newOwner;
        }else{
            System.out.println("Invalid owner name provided.");
        }
    }
    public void getLibraryDetails(){
        System.out.println("Library name: " + this.name);
        System.out.println("Library address: " + this.address);
        System.out.println("Library owner: " + this.owner);
    }
}

class Book{
    private String title;
    private String author;
    private String publisher;
    private boolean isAvailable;
    // Book(String title, String author, String publisher, boolean isAvailable){
    //     this.title= title;
    //     this.author = author;
    //     this.publisher = publisher;
    //     this.isAvailable = isAvailable;
    // }

    public void getBookDetails(){}
    public boolean checkAvailability(){
        if(this.isAvailable){
            return true;
        }
        return false;
    }
    public void createBook(String title, String author, String publisher, boolean isAvailable){
        if(title!=null && !title.isEmpty() && author!=null && !author.isEmpty() && publisher!=null && !publisher.isEmpty()){
            this.title= title;
            this.author = author;
            this.publisher = publisher;
            this.isAvailable = isAvailable;
        }else{
            System.out.println("Invalid book details provided.");
        }
    }
    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public void borrowBook(){
        if(this.isAvailable){
            this.isAvailable = false;
            System.out.println("You have borrowed the book: " + this.title);
        }
        else{
            System.out.println("Sorry this book is not available");
        }
    }
    public void returnBook(){
        if(!this.isAvailable){
            this.isAvailable = true;
            System.out.println("You have returned the book: " + this.title);
        }
        else{
            System.out.println("This book was not borrowed.");
        }
    }
}




// Improvements to made in the design

// Improvement 1 — Constructors instead of createBook().
// Instead:

// Book book = new Book(
//     "The Great Gatsby",
//     "F. Scott Fitzgerald",
//     "Scribner"
// );

// Notice something.

// I removed

// boolean isAvailable

// from the constructor.

// Why?

// Because every new book should start as available.

// The user shouldn't decide that.

// The object should.

// Improvement 2 — Don't let outsiders decide everything

// Imagine this constructor:

// new Book(..., false);

// Who says the book is unavailable?

// Maybe nobody has borrowed it yet.

// That's a business rule the Book class should control.
// Improvement 3 — Method names

// Instead of

// borrowBook()

// I'd simply write

// borrow()

// Improvement 5 — getLibraryDetails()

// Right now:

// System.out.println(...)

// inside the class.

// In real applications, domain objects usually don't print themselves. They return data, and another layer (UI, API, etc.) decides how to display it.