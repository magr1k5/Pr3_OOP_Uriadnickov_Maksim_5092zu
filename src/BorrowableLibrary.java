import java.util.HashMap;
import java.util.Map;

public class BorrowableLibrary<T extends  LibraryItem> extends  Library<T> {
    Map<T, Boolean> borrowedItems = new HashMap<>();
    public void borrowItem(T item) {
        borrowedItems.put(item, true);
    }
    public void returnItem(T item) {
        borrowedItems.remove(item);
    }

    @Override
    public void showAllItems() {
        for (T item : items) {
            item.showInfo();
            Boolean isBorrowed = borrowedItems.get(item);
            if (isBorrowed != null && isBorrowed) {
                System.out.println("Взята в аренду");
            } else {
                System.out.println("Доступна");
            }
        }
    }
}
