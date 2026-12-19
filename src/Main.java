public class Main  {
    public static void main(String[] args) {
        Library<LibraryItem> lib = new Library<>();        // пустая библиотека

        Book bookTest = new Book("1984", "Orwell", 320);
        Magazine magazineTest = new Magazine("Forbes", "Smith", 5);
        DigitalBook digitalTest = new DigitalBook("Java", "Bloch", 400, 5.2);

        lib.addItem(bookTest);        // ← ДОБАВИТЬ в библиотеку
        lib.addItem(magazineTest);
        lib.addItem(digitalTest);

        BorrowableLibrary<Book> bookLib = new BorrowableLibrary<>();

        Book b1 = new Book("Clean Code", "Martin", 464);
        Book b2 = new Book("Effective Java", "Bloch", 400);
        Book b3 = new Book("Java Concurrency", "Goetz", 400);

        bookLib.addItem(b1);      // ← addItem унаследован от Library
        bookLib.addItem(b2);
        bookLib.addItem(b3);

        bookLib.borrowItem(b2);   // ← метод из BorrowableLibrary

        bookLib.showAllItems();
    }
}

