public class Book extends LibraryItem {

    private int pages;

    public Book(String title, String author , int pages) {
        super(title, author);
        this.pages = pages;
    }

    @Override
    public void showInfo() {
        System.out.println("Title: " + this.getTitle() + "\nAuthor: " + this.getAuthor() + "\nPages: " + this.pages);
    }
}
