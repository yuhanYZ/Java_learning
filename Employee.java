public class Employee {
    private int number;
    private String name;
    private String address;
    public Employee(int number,String name,String address){
        this.number =number;
        this.name =name;
        this.address =address;
    }
    @Override
    public String toString(){
        return "Number: " + number +
               "\nName: " + name +
               "\nAddress: " + address;
    }
}
