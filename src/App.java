import theEditor.editer;
import theChalenge.stocksManagement;
import books.book;
import manager.managementLibrary;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception{
        System.out.println("...Library Mangement System...");
        Scanner sc=new Scanner(System.in);
        ArrayList<book> record=new ArrayList<>();
        editer edit=new editer(sc, record);
        stocksManagement sm=new stocksManagement();
        managementLibrary ml=new managementLibrary(sc, record);
        boolean isright=true;
        while (isright) {
            try{
                System.out.println("...Menu...");
                System.out.println("1:...Libraren...");
                System.out.println("2:....Editer....");
                System.out.println("3:...Current Stock...");
                System.out.println("4:...Exit...");
                System.out.print("Enter Choose Action do you want to perform = ");
                 int choice=sc.nextInt();
                 sc.nextLine();
        switch (choice) {
            case 1:
                System.out.println("...Libraren can perform these tasks...");        
                System.out.println("1:...Add books...");
                System.out.println("2:...View list...");
                System.out.println("3:...Update book...");
                System.out.println("4...Remove book...");
                System.out.print("Enter Choose Action do you want to perform = ");
                int x=sc.nextInt();
                sc.nextLine();
                switch (x) {
                    case 1:   
                      ml.addBooks();
                      ml.show();
                      break;
                    case 2: 
                      ml.show();
                       break;
                     case 3:
                        System.out.print("Enter the Book id That you want to Update = ");
                        int id=sc.nextInt();
                       ml.update(id);
                       ml.show();
                       break;
                    case 4: 
                       ml.remove(sc.nextInt());
                       ml.show();
                       break;
                
                     default:
                        System.out.println("Invalid Choice");
                          break;
                }
                    break;
            case 2:
                System.out.println("...The Editer tells is Book issued or not...");
                System.out.println();
                System.out.print("Enter id of book that you want to Change its States = ");
                int id=sc.nextInt();
                sc.nextLine();
                edit.Editer(id);
                break;
            case 3:
                sm.checkStock(record);
                break;
            case 4:
                isright=false;
                System.out.println("Program is End");
                break;
            default:
                System.out.println("Invalid Choice");
                break; 
        }
    }
    catch(InputMismatchException e){
        System.out.println(e.getMessage());
    }
    catch(Exception e){
        System.out.println("Something went wrong");
    }
    }   
    sc.close();
}
}
