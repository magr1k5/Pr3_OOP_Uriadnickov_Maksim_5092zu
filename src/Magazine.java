public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, String author, int issueNumber) {
        super(title, author);
        this.issueNumber = issueNumber;
    }

    @Override
    void showInfo() {
        System.out.println("Title: " + this.getTitle() + "\nAuthor: " + this.getAuthor() + "\nNumber: " + this.issueNumber);
    }
}