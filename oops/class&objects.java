
class Main{
   
    public static void main(String args[]){
         Library library = new Library("City Library", "123 Main St", "John Doe");
    Book book = new Book("  The Great Gatsby", "F. Scott Fitzgerald", "Scribner", true);
        library.getLibraryDetails();
        System.out.println("Is the book available? " + book.checkAvailability());
    }
}


class Library{
    String name;
    String address;
    String owner;
    Library(String name, String address, String owner){
        this.name = name;
        this.address = address;
        this.owner = owner;
    }
    public void getLibraryDetails(){
        System.out.println("Library name: " + this.name);
        System.out.println("Library address: " + this.address);
        System.out.println("Library owner: " + this.owner);
    }
}

class Book{
    String title;
    String author;
    String publisher;
    boolean isAvailable;
    Book(String title, String author, String publisher, boolean isAvailable){
        this.title= title;
        this.author = author;
        this.publisher = publisher;
        this.isAvailable = isAvailable;
    }

    public void getBookDetails(){}
    public boolean checkAvailability(){
        if(this.isAvailable){
            return true;
        }
        return false;
    }
}


