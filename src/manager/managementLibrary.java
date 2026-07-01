package manager;
import java.util.ArrayList;
import java.util.Scanner;
import books.book;
public class managementLibrary {
        Scanner sc;
    ArrayList<book> record;
    public managementLibrary(Scanner sc, ArrayList<book> record){
        this.sc=sc;
        this.record=record;
    }
    private int getId() {
        return record.size() == 0 ? 1 : record.size() + 1;
    }
    public void addBooks(){
        System.out.print("Enter Book Title = ");
        String title=sc.nextLine();
        System.out.print("Enter Book Aurther Name = ");
        String aurtherName=sc.nextLine();
        book b=new book(getId(), title, aurtherName);
        record.add(b);
        System.out.println("Book has been added");
    }
    public void show(){
        System.out.println("The list is = ");
        System.out.println(record);
    }
    public void update(int id) {
    if (id > 0 && id <= record.size()) {
        book b = record.get(id - 1);
        sc.nextLine();
        System.out.print("Enter New Title = ");
        b.setTitle(sc.nextLine());
        System.out.print("Enter New Author = ");
        b.setAurtherName(sc.nextLine());
        System.out.println("Book updated successfully");
    } else {
        System.out.println("Book not found!");
    }
}
    public void remove(int id){
        System.out.print("Enter the Id of the Book you want to Remove = ");
        record.remove(id-1);
        System.out.println("Book Removed");
    }
}