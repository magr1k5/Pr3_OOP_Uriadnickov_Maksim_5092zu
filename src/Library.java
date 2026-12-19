import java.util.ArrayList;
import java.util.List;

public class Library<T extends LibraryItem> {
    List<T> items = new ArrayList<T>();

    public void   addItem(T item){
        items.add(item);
    }
    public void   removeItem(T item){
        items.remove(item);
    }
    public void showAllItems() {
        for (T item : items) {
            item.showInfo();
        }
    }
}
