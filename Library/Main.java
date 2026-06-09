package Library;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<LibraryItem> L1 =new ArrayList<LibraryItem>();
        book b1= new book("Java Programming",5);
        DVD d1 = new DVD("Marvel Movie", 4);
        book b2= new book("Database Systems",7);
        L1.add(b1);
        L1.add(d1);
        L1.add(b2);
        System.out.println("Java Programming Fee: $" + b1.borrowFee());
        System.out.println("Marvel Movie Fee: $" + d1.borrowFee());
        System.out.println("Database Systems Fee: $"+b2.borrowFee());
        double totalFee = 0;
        for(LibraryItem item :L1){
            totalFee += item.borrowFee();
        }
        System.out.println("Total Fee: $" + totalFee);
    }
}
