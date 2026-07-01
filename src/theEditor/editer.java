package theEditor;
import books.book;
import java.util.ArrayList;
import java.util.Scanner;
public class editer {
    Scanner sc;
    ArrayList<book> record;
    public editer(Scanner sc,ArrayList<book> record){
        this.sc=sc;
        this.record=record;
    }
    public  void Editer(int id){
        book b=record.get(id-1);
        if (id>=0 && id<=record.size()) {
        System.out.print("Enter the book State = ");
        boolean isIssued=sc.nextBoolean();
        b.setIssued(isIssued);
        }
        System.out.println(record);
    }
}
