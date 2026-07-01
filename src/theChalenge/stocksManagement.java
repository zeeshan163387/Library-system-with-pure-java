package theChalenge;
import java.util.ArrayList;
import books.book;
public class stocksManagement {
    public void checkStock(ArrayList<book> record) {
    int available = 0;
    for(book b : record) {
        if(!b.isIssued()) available++;
    }
    System.out.println("Books currently on shelf: " + available);
}
}