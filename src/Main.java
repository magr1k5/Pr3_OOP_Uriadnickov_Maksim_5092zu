public class Main {
    public static void main(String[] args) {
        Library<LibraryItem> library = new Library<>();
        library.addItem(new Book("1984", "Orwell", 320));
        library.addItem(new Magazine("Forbes", "Smith", 5));
        library.addItem(new DigitalBook("Java", "Bloch", 400, 5.2));
        library.showAllItems();

        BorrowableLibrary<Book> books = new BorrowableLibrary<>();
        Book first = new Book("Clean Code", "Martin", 464);
        Book second = new Book("Effective Java", "Bloch", 400);
        books.addItem(first);
        books.addItem(second);
        books.borrowItem(first);
        books.borrowItem(second);
        books.showAllItems();
        books.returnItem(first);
        books.showAllItems();
    }
}
