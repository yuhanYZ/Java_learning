package practice2;
import java.util.ArrayList;



public class test {
    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();

        staff.add(new Admin(80000));
        staff.add(new Casual(30, 20));
        staff.add(new Admin(90000));

        for (Employee e : staff) {
            System.out.println(e.earning());
        }
    }
}