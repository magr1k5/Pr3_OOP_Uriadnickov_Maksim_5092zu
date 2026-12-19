public class DigitalBook extends Book {

    private double filSize;

    public DigitalBook(String title, String author, int pages, double filSize) {
        super(title, author, pages);
        this.filSize = filSize;
    }

    @Override
    public void showInfo()
    {
        super.showInfo();
        System.out.println("Fil Size: " + filSize);
    }

}
